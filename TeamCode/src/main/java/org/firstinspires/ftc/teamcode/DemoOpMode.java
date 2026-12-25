package org.firstinspires.ftc.teamcode;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.subsystems.Robot;

import java.util.LinkedHashMap;
import java.util.Map;

import dev.nextftc.hardware.actuators.NextMotor;

@TeleOp
public class DemoOpMode extends OpMode {
    Robot robot;
    private final PoseFactory poses = PoseFactory.degrees();

    private final Pose startPose = poses.of(133, 8, 180);
    private final Map<LynxModule, LynxModule.BulkCachingMode> previousBulkCachingModes =
            new LinkedHashMap<>();
    boolean shooting = false;
    double dt = 0, lastTime = 0;
    private final ElapsedTime runtime = new ElapsedTime();

    @Override
    public void init() {
        NextMotor.Companion.getMotorEventLoop().clear();
        robot = new Robot(hardwareMap);
        for (LynxModule hub : hardwareMap.getAll(LynxModule.class)) {
            previousBulkCachingModes.put(hub, hub.getBulkCachingMode());
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }
        robot.flower.activate();
        robot.drivetrain.resetFieldHeading();
        robot.drivetrain.setPose(startPose);
        robot.shooter.setTargetRpm(3000);
//        robot.gate.deactivate();
        robot.turret.activate();
        robot.turret.setPosition(0.5);
        runtime.reset();
        robot.shooter.start();
    }

    @Override
    public void loop() {
        dt = runtime.seconds() - lastTime;
        lastTime = runtime.seconds();
        for (LynxModule hub : previousBulkCachingModes.keySet()) {
            hub.clearBulkCache();
        }
        NextMotor.Companion.getMotorEventLoop().poll();
        if (gamepad1.yWasPressed()) {
            robot.intake.outtake(1);
        }
        else {
            boolean pressed = gamepad1.aWasPressed();
            if (pressed && robot.intake.getCurrentPower()== 0) {
                robot.intake.intake(1);
            } else if (pressed) {
                robot.intake.stop();
            }
        }
        shooting = gamepad1.x;
        if (shooting) {
            robot.flower.shooting();
//            robot.gate.activate();
            robot.intake.intake(1);
        } else {
            robot.flower.activate();
//            robot.gate.deactivate();
        }
        if (gamepad1.bWasPressed()) {
            if (robot.shooter.isRunning()) {
                robot.shooter.stop();
            } else {
                robot.shooter.start();
            }
        }
//        robot.drivetrain.drive(gamepad1, 1);
        robot.shooter.update();
        robot.drivetrain.drive(gamepad1, 0.4, false);
        int mult = gamepad1.dpad_left?-1:(gamepad1.dpad_right?1:0);
        robot.turret.adjustPosition(mult * 0.4 * dt);
    }

    @Override
    public void stop() {
        try {
            if (robot != null) robot.close();
        } finally {
            try {
                NextMotor.Companion.getMotorEventLoop().poll();
            } finally {
                NextMotor.Companion.getMotorEventLoop().clear();
                previousBulkCachingModes.forEach((hub, mode) -> {
                    hub.clearBulkCache();
                    hub.setBulkCachingMode(mode);
                });
                previousBulkCachingModes.clear();
            }
        }
    }
}
