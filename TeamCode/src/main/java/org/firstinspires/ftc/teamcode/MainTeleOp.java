package org.firstinspires.ftc.teamcode;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import io.github.manosfps1pt.ftclogger.StructuredRobotDataClient;
import io.github.manosfps1pt.ftclogger.LoggerConfig;
import dev.nextftc.hardware.actuators.NextMotor;
import io.github.manosfps1pt.ftclogger.NextBindings;
import io.github.manosfps1pt.ftclogger.SignalChannel;
import io.github.manosfps1pt.ftclogger.protocol.ChannelRole;

import org.firstinspires.ftc.teamcode.subsystems.AimingMath;
import org.firstinspires.ftc.teamcode.subsystems.Robot;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

import java.util.LinkedHashMap;
import java.util.Map;

@TeleOp(name = "Main TeleOp")
public class MainTeleOp extends OpMode {
    private final PoseFactory poses = PoseFactory.degrees();
    //    private final Pose startPose = poses.of(133, 8, 180);
    private final Pose startPose = poses.of(141.5-7.2, 8.6, 180);
    private static final int CAPTURE_HZ = 100;
    private final Map<LynxModule, LynxModule.BulkCachingMode> previousBulkCachingModes =
            new LinkedHashMap<>();
    private long lastDisplayNanos;
    private Robot robot;
    private StructuredRobotDataClient client;
    private PedroFollowerLogger pedroLogger;
    private final ElapsedTime runtime = new ElapsedTime();
    double dt = 0, lastTime = 0, target_degrees = 0;
    private boolean turret_auto_tracking = false, isRed=false, shooting=false;

    @Override
    public void init() {
        // NextMotor binds each new instance to a shared loop. Drop stale bindings first.
        NextMotor.Companion.getMotorEventLoop().clear();
        try {
            robot = new Robot(hardwareMap);
            LoggerConfig defaults = LoggerConfig.defaults();
            client = new StructuredRobotDataClient("Main TeleOp")
                    .configure(new LoggerConfig(defaults.robotId, defaults.transport, CAPTURE_HZ, 750,
                            1024, defaults.retainedRecordings, defaults.recordingBytes))
                    .addRuntime(runtime).addGamepads(gamepad1, gamepad2);
            java.util.Iterator<com.qualcomm.robotcore.hardware.VoltageSensor> voltages = hardwareMap.voltageSensor.iterator();
            if (voltages.hasNext()) client.addVoltageSensor(voltages.next());
            NextBindings.addMotor(client,"intake","Intake Motor",robot.intake.hardware(),robot.intake::getCurrentPower);
            NextBindings.addMotor(client,"shooter","Shooter Motor",robot.shooter.hardware(),robot.shooter::getAppliedPower);
            client.addRgbIndicator("fos", "Gate RGB Indicator", robot.fos.getIndicator()::getPosition);
            client.addChannel(SignalChannel.number("shooter.targetRpm", "Shooter target RPM", "shooter", "velocity", "RPM", ChannelRole.TARGET, CAPTURE_HZ, robot.shooter::getTargetRpm));
            client.addChannel(SignalChannel.number("shooter.commandedRpm", "Shooter ramped RPM", "shooter", "velocity", "RPM", ChannelRole.COMMAND, CAPTURE_HZ, robot.shooter::getCommandedRpm));
            client.addChannel(SignalChannel.number("shooter.measuredRpm", "Shooter measured RPM", "shooter", "velocity", "RPM", ChannelRole.MEASURED, CAPTURE_HZ, robot.shooter::getMeasuredRpm));
            client.addChannel(SignalChannel.number("shooter.speedErrorRpm", "Shooter speed error", "shooter", "velocity", "RPM", ChannelRole.ERROR, CAPTURE_HZ, robot.shooter::getSpeedErrorRpm));
            client.addChannel(SignalChannel.flag("shooter.atSpeed", "Shooter at speed", "shooter", ChannelRole.STATUS, CAPTURE_HZ, robot.shooter::isAtSpeed));
            NextBindings.addMotor(client,"drivetrain.frontLeft","Front Left Motor",robot.drivetrain.frontLeft);
            NextBindings.addMotor(client,"drivetrain.frontRight","Front Right Motor",robot.drivetrain.frontRight);
            NextBindings.addMotor(client,"drivetrain.backLeft","Back Left Motor",robot.drivetrain.backLeft);
            NextBindings.addMotor(client,"drivetrain.backRight","Back Right Motor",robot.drivetrain.backRight);
            client.addChannel(SignalChannel.number("shooter.supplyVoltage", "Shooter compensation voltage", "shooter", "voltage", "V", ChannelRole.MEASURED, CAPTURE_HZ, robot.shooter::getSupplyVoltage));
            client.addChannel(SignalChannel.flag("shooter.voltageValid", "Shooter voltage valid", "shooter", ChannelRole.STATUS, CAPTURE_HZ, robot.shooter::isVoltageValid));
            client.addDevice("turret", "Turret", "turret", "servo");
            client.addChannel(SignalChannel.number("turret.targetPosition", "Turret target position", "turret", "position", "deg", ChannelRole.TARGET, CAPTURE_HZ, robot.turret::getTargetPosition));
            client.addChannel(SignalChannel.flag("turret.active", "Turret PWM active", "turret", ChannelRole.STATUS, CAPTURE_HZ, robot.turret::isActive));
            client.addDevice("aiming", "Aiming", "aiming", "controller");
            client.addChannel(SignalChannel.number("aiming.targetDegrees", "Aiming target degrees", "aiming", "angle", "deg", ChannelRole.TARGET, CAPTURE_HZ, () -> target_degrees));
            client.addChannel(SignalChannel.flag("aiming.autoTracking", "Turret auto-tracking", "aiming", ChannelRole.STATUS, CAPTURE_HZ, () -> turret_auto_tracking));
            client.addDevice("match", "Match State", "match", "state");
            client.addChannel(SignalChannel.flag("alliance.isRed", "Alliance is Red", "match", ChannelRole.STATUS, CAPTURE_HZ, () -> isRed));
            client.addPose("localization", "Follower Pose", () -> {
                Pose pose = robot.drivetrain.follower.pose();
                return StructuredRobotDataClient.PoseValue.of(pose.x(), pose.y(), pose.heading());
            });
            pedroLogger = PedroFollowerLogger.attach(client, robot.drivetrain.follower);

            client.start();

            for (LynxModule hub : hardwareMap.getAll(LynxModule.class)) {
                previousBulkCachingModes.put(hub, hub.getBulkCachingMode());
                hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
            }
        } catch (RuntimeException error) {
            try { stop(); } catch (RuntimeException cleanup) { error.addSuppressed(cleanup); }
            throw error;
        }
    }

    @Override
    public void start() {
        robot.drivetrain.resetFieldHeading();
        runtime.reset();
        client.markStarted();
        robot.turret.activate();
        robot.drivetrain.setPose(startPose);
    }

    @Override
    public void loop() {
        // Control, logging, and display share the next bulk response from each hub.
        for (LynxModule hub : previousBulkCachingModes.keySet()) {
            hub.clearBulkCache();
        }

        dt = runtime.seconds() - lastTime;
        lastTime = runtime.seconds();

        robot.drivetrain.drive(gamepad1, 1, true);
        if (gamepad1.leftBumperWasReleased()) {
            robot.flower.activate();
        }

        if (gamepad1.left_bumper) {
            robot.gate.activate(); //
            robot.intake.intake(1.0);
            robot.flower.shooting();
            shooting=true;
        }
        else {
            shooting=false;
            robot.gate.deactivate();
        }
        if (!shooting) {
            if (gamepad1.right_trigger_pressed) {
                robot.flower.deactivate();
                robot.intake.intake(1.0);
                robot.gate.deactivate();
            } else if (gamepad1.rightTriggerWasReleased()) {
                robot.flower.activate();
                robot.intake.stop();
                robot.gate.deactivate();
            } else if (gamepad1.rightBumperWasPressed()) {
                if (robot.intake.getCurrentPower() == 0) {
                    robot.gate.deactivate();
                    robot.intake.intake(1.0);
                    robot.flower.activate();
                } else {
                    robot.intake.stop();
                    robot.flower.activate();
                }
            }
        }
        if (gamepad1.yWasPressed()) {
            robot.intake.outtake(1.0);
        }
        robot.fos.showGateState(robot.gate.getState());
//        robot.fos.changeBrightness(gamepad1.right_stick_y * dt);
        if (gamepad1.xWasPressed()) {
            if (robot.shooter.isRunning()) {
                robot.shooter.stop();
            } else {
                robot.shooter.start();
            }
        }
        if (gamepad1.dpadUpWasPressed()) robot.shooter.adjustTargetRpm(Shooter.TARGET_STEP_RPM);
        if (gamepad1.dpadDownWasPressed()) robot.shooter.adjustTargetRpm(-Shooter.TARGET_STEP_RPM);

        if (gamepad1.leftTriggerWasPressed()) isRed^=true;
        if (gamepad1.bWasPressed()) turret_auto_tracking ^= true;

        if (turret_auto_tracking) {
            target_degrees = AimingMath.getTurretAngleDegrees(robot.drivetrain.follower.pose(), isRed);
            robot.turret.setPosition(robot.turret.degToPos(target_degrees));
        } else {
            if (gamepad1.dpadRightWasPressed()) robot.turret.adjustPosition(0.1);
            if (gamepad1.dpadLeftWasPressed()) robot.turret.adjustPosition(-0.1);
        }


        if (gamepad1.startWasPressed()) robot.turret.activate();
        if (gamepad1.backWasPressed()) robot.turret.deactivate();

//        if (gamepad1.leftBumperWasPressed()) robot.shooter.changeHoodPosition(-0.1);
//        if (gamepad1.aWasPressed()) robot.shooter.changeHoodPosition(0.1);

        robot.shooter.changeHoodPosition(gamepad1.right_stick_y*dt*.5);

        robot.shooter.update();
        // NextMotor applies the requested powers when its motor loop is polled.
        NextMotor.Companion.getMotorEventLoop().poll();

        // Capture before the slower Driver Station display work. Actual rate follows loop cadence.
        Map<String, Object> snapshot = client.createDataSnapshot();
        pedroLogger.capture(snapshot);
        client.publishLoop(snapshot, gamepad1, gamepad2);
        long displayNow = System.nanoTime();
        if (displayNow - lastDisplayNanos < 100_000_000L) return;
        lastDisplayNanos = displayNow;

        telemetry.addLine("Controls: RB toggle intake mode (intake on, flower/gate off) | RT hold flower mode (flower/intake on, gate off) | Y outtake | LB shoot | LT toggle alliance | X shooter on/off | B auto-track on/off | Right stick Y hood | D-pad Up/Down shooter RPM | D-pad Left/Right manual turret | Start/Back turret PWM on/off");
        telemetry.addData("Shooter state", robot.shooter.isRunning() ? "RUNNING" : "OFF");
        telemetry.addData("Shooter target", "%.0f RPM", robot.shooter.getTargetRpm());
        telemetry.addData("Shooter ramped command", "%.0f RPM", robot.shooter.getCommandedRpm());
        telemetry.addData("Shooter measured", "%.0f RPM", robot.shooter.getMeasuredRpm());
        telemetry.addData("Shooter speed error", "%.0f RPM", robot.shooter.getSpeedErrorRpm());
        telemetry.addData("Shooter at speed", robot.shooter.isAtSpeed());
        telemetry.addData("Shooter applied power", "%.2f", robot.shooter.getAppliedPower());
        telemetry.addData("Turret commanded position", "%.2f", robot.turret.getTargetPosition());
        telemetry.addData("Turret PWM active", robot.turret.isActive());
        telemetry.addData("target_degrees", "%.2f", target_degrees);
        telemetry.addData("X coord", "%.2f", robot.drivetrain.follower.pose().x());
        telemetry.addData("Y coord", "%.2f", robot.drivetrain.follower.pose().y());
        telemetry.addData("heading", "%.2f", robot.drivetrain.follower.pose().heading());
        telemetry.addData("Intake power", "%.2f", robot.intake.getCurrentPower());
        telemetry.addData("Gate state", robot.gate.getState());
        telemetry.addData("Intake current", "%.2f A",
                robot.intake.hardware().getCurrent().getMagnitude());
        telemetry.addData("Shooter current", "%.2f A",
                robot.shooter.hardware().getCurrent().getMagnitude());
        telemetry.addData("Shooter compensation voltage", "%.2f V", robot.shooter.getSupplyVoltage());
        telemetry.addData("Shooter voltage valid", robot.shooter.isVoltageValid());
        telemetry.addData("Is Red", isRed);
        telemetry.addData("Logger", "%s / %s", client.transportMode(), client.status());
        telemetry.addData("Logger sample interval", "%.1f ms requested", 1000.0 / CAPTURE_HZ);
        telemetry.addData("Logger queue / dropped", "%d / %d", client.getQueuedPacketCount(), client.getDroppedPacketCount());
        telemetry.addData("Logger error", client.getLastError());
        telemetry.update();
    }

    @Override
    public void stop() {
        try {
            if (robot != null) robot.close();
        } finally {
            try {
                NextMotor.Companion.getMotorEventLoop().poll();
            } finally {
                // Flush the stop commands before discarding this run's motor callbacks.
                NextMotor.Companion.getMotorEventLoop().clear();
                previousBulkCachingModes.forEach((hub, mode) -> {
                    hub.clearBulkCache();
                    hub.setBulkCachingMode(mode);
                });
                previousBulkCachingModes.clear();
                if (client != null) client.close();
            }
        }
    }
}