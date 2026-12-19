package org.firstinspires.ftc.teamcode;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.subsystems.Robot;

import java.util.LinkedHashMap;
import java.util.Map;

import dev.nextftc.hardware.actuators.NextMotor;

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
        robot.gate.deactivate();
        robot.turret.activate();
        robot.turret.setPosition(0.5);
        runtime.reset();
    }

    @Override
    public void loop() {
        dt = runtime.seconds() - lastTime;
        lastTime = runtime.seconds();
        for (LynxModule hub : previousBulkCachingModes.keySet()) {
            hub.clearBulkCache();
            NextMotor.Companion.getMotorEventLoop().poll();
        }
        if (gamepad1.aWasPressed() && robot.intake.getCurrentPower()== 0) {
            robot.intake.intake(1);
        } else if (gamepad1.aWasPressed()) {
            robot.intake.stop();
        }
        shooting = gamepad1.x;
        if (shooting) {
            robot.flower.shooting();
            robot.gate.activate();
            robot.intake.intake(1);
        } else {
            robot.flower.activate();
        }
        robot.drivetrain.drive(gamepad1, 1);
        robot.shooter.update();
        robot.drivetrain.drive(gamepad1, 0.4);
        int mult = gamepad1.dpad_left?1:(gamepad1.dpad_right?-1:0);
        robot.turret.adjustPosition(mult * 0.1 * dt);
    }
}
