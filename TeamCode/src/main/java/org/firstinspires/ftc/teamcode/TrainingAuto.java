package org.firstinspires.ftc.teamcode;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import dev.nextftc.hardware.actuators.NextMotor;

import org.firstinspires.ftc.teamcode.subsystems.Robot;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

import static com.pedropathing.api.Paths.line;

@Disabled
@Autonomous(name = "Training Auto", group = "Training")
public final class TrainingAuto extends OpMode {
    private static final boolean RUN_MECHANISMS = false; // Drive only on the first test.

    // Each pose is (x in inches, y in inches, heading in degrees).
    private final PoseFactory poses = PoseFactory.degrees();
    private final Pose startPose = poses.of(0, 0, 0);
    private final Pose pickupPose = poses.of(18, 0, 0);
    private final Pose scorePose = poses.of(18, 18, 0);
    private final Pose parkPose = poses.of(30, 18, 0);
    private Path toPickup, toScore, toPark;

    private Robot robot;
    private Follower follower;
    private int pathState;
    private final ElapsedTime gateTimer = new ElapsedTime();

    @Override
    public void init() {
        NextMotor.Companion.getMotorEventLoop().clear();
        robot = new Robot(hardwareMap);
        follower = robot.drivetrain.follower;
        buildPaths();
        follower.setPose(startPose);
        pathState = 0;
    }

    private void buildPaths() {
        toPickup = line(startPose, pickupPose);
        toScore = line(pickupPose, scorePose);
        toPark = line(scorePose, parkPose);
    }

    private void autonomousPathUpdate() {
        switch (pathState) {
            case 0: // Start collecting and drive to pickup.
                if (RUN_MECHANISMS) {
                    robot.gate.deactivate(); // Close the gate.
                    robot.flower.activate();
                    robot.intake.intake(1.0);
                    // robot.crWheel.setPower(-1.0); // Optional inward wheel, as in Main TeleOp.
                }
                follower.follow(toPickup);
                pathState = 1;
                break;

            case 1: // At pickup, stop collecting and drive to score.
                if (!follower.following()) {
                    if (RUN_MECHANISMS) {
                        robot.intake.stop();
                        robot.crWheel.stop();
                        robot.flower.deactivate();
                        robot.turret.activate();
                        robot.turret.setPosition(0.5);
                        robot.shooter.setHoodPosition(0.5);
                        robot.shooter.setTargetRpm(Shooter.DEFAULT_TARGET_RPM);
                        robot.shooter.start();
                    }
                    follower.follow(toScore);
                    pathState = 2;
                }
                break;

            case 2: // At score, wait for shooter speed before opening the gate.
                if (!follower.following() && (!RUN_MECHANISMS || robot.shooter.isAtSpeed())) {
                    if (RUN_MECHANISMS) robot.gate.activate();
                    gateTimer.reset();
                    pathState = 3;
                }
                break;

            case 3: // Close the gate after half a second, then drive to park.
                if (!RUN_MECHANISMS || gateTimer.seconds() >= 0.5) {
                    if (RUN_MECHANISMS) {
                        robot.gate.deactivate();
                        robot.shooter.stop();
                    }
                    follower.follow(toPark);
                    pathState = 4;
                }
                break;

            case 4: // Finish when the parking path ends.
                if (!follower.following()) requestOpModeStop();
                break;
        }
    }

    @Override
    public void loop() {
        // FTC calls loop() repeatedly. Pedro and the shooter both need updates to keep moving.
        follower.update();
        autonomousPathUpdate();
        robot.shooter.update();
        NextMotor.Companion.getMotorEventLoop().poll();

        if (RUN_MECHANISMS) robot.fos.showGateState(robot.gate.getState());
        telemetry.addData("Step", pathState);
        telemetry.addData("Pose", follower.pose());
        telemetry.update();
    }

    @Override
    public void stop() {
        if (robot == null) return;
        follower.stop();
        follower.drivetrain.stop();
        if (RUN_MECHANISMS && pathState > 0) {
            robot.gate.deactivate();
            robot.flower.deactivate();
            robot.fos.showGateState(robot.gate.getState());
        }
        robot.close();
        NextMotor.Companion.getMotorEventLoop().poll();
        NextMotor.Companion.getMotorEventLoop().clear();
    }
}
