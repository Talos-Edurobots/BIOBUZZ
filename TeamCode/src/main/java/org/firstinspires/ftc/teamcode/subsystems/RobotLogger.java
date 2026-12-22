package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;

import io.github.manosfps1pt.ftclogger.LoggerConfig;
import io.github.manosfps1pt.ftclogger.NextBindings;
import io.github.manosfps1pt.ftclogger.SignalChannel;
import io.github.manosfps1pt.ftclogger.StructuredRobotDataClient;
import io.github.manosfps1pt.ftclogger.protocol.ChannelRole;

import java.util.Iterator;

/** BIOBUZZ's robot telemetry schema, kept out of the OpMode control loop. */
public final class RobotLogger {
    private static final int CAPTURE_HZ = 100;

    private RobotLogger() { }

    public static StructuredRobotDataClient create(OpMode opMode, Robot robot, ElapsedTime runtime) {
        LoggerConfig defaults = LoggerConfig.defaults();
        StructuredRobotDataClient client = new StructuredRobotDataClient(opMode.getClass().getSimpleName())
                .configure(new LoggerConfig(defaults.robotId, defaults.transport, CAPTURE_HZ, 750,
                        1024, defaults.retainedRecordings, defaults.recordingBytes))
                .addRuntime(runtime)
                .addGamepads(opMode.gamepad1, opMode.gamepad2);

        Iterator<VoltageSensor> voltages = opMode.hardwareMap.voltageSensor.iterator();
        if (voltages.hasNext()) client.addVoltageSensor(voltages.next());

        NextBindings.addMotor(client, "intake", "Intake Motor", robot.intake.hardware(), robot.intake::getCurrentPower);
        NextBindings.addMotor(client, "shooter", "Shooter Motor", robot.shooter.hardware(), robot.shooter::getAppliedPower);
        NextBindings.addMotor(client, "drivetrain.frontLeft", "Front Left Motor", robot.drivetrain.frontLeft);
        NextBindings.addMotor(client, "drivetrain.frontRight", "Front Right Motor", robot.drivetrain.frontRight);
        NextBindings.addMotor(client, "drivetrain.backLeft", "Back Left Motor", robot.drivetrain.backLeft);
        NextBindings.addMotor(client, "drivetrain.backRight", "Back Right Motor", robot.drivetrain.backRight);
        client.addRgbIndicator("fos", "Gate RGB Indicator", robot.fos.getIndicator()::getPosition);
        client.addChannel(SignalChannel.number("shooter.targetRpm", "Shooter target RPM", "shooter", "velocity", "RPM", ChannelRole.TARGET, CAPTURE_HZ, robot.shooter::getTargetRpm));
        client.addChannel(SignalChannel.number("shooter.commandedRpm", "Shooter ramped RPM", "shooter", "velocity", "RPM", ChannelRole.COMMAND, CAPTURE_HZ, robot.shooter::getCommandedRpm));
        client.addChannel(SignalChannel.number("shooter.measuredRpm", "Shooter measured RPM", "shooter", "velocity", "RPM", ChannelRole.MEASURED, CAPTURE_HZ, robot.shooter::getMeasuredRpm));
        client.addChannel(SignalChannel.number("shooter.speedErrorRpm", "Shooter speed error", "shooter", "velocity", "RPM", ChannelRole.ERROR, CAPTURE_HZ, robot.shooter::getSpeedErrorRpm));
        client.addChannel(SignalChannel.flag("shooter.atSpeed", "Shooter at speed", "shooter", ChannelRole.STATUS, CAPTURE_HZ, robot.shooter::isAtSpeed));
        client.addChannel(SignalChannel.number("shooter.supplyVoltage", "Shooter compensation voltage", "shooter", "voltage", "V", ChannelRole.MEASURED, 20, robot.shooter::getSupplyVoltage));
        client.addChannel(SignalChannel.flag("shooter.voltageValid", "Shooter voltage valid", "shooter", ChannelRole.STATUS, CAPTURE_HZ, robot.shooter::isVoltageValid));
        client.addChannel(SignalChannel.text("drivetrain.pedroFollowerLog", "PedroPathing follower log", "drivetrain", ChannelRole.DIAGNOSTIC, 10,
                () -> followerLog(robot)));
        return client;
    }

    private static String followerLog(Robot robot) {
        String message = robot.drivetrain.follower.debug().toString();
        return message.length() <= 8_000 ? message : message.substring(0, 8_000);
    }
}
