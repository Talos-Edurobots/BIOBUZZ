package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.pedro.Constants;

import dev.nextftc.hardware.RobotController;
import dev.nextftc.hardware.actuators.NextMotor;

public class Drivetrain {
    private static Drivetrain instance;
    public NextMotor frontLeft, frontRight, backLeft, backRight;
    public Follower follower;

    public static synchronized Drivetrain get(HardwareMap hwmap) {
        if (instance == null) {
            instance = new Drivetrain(hwmap);
        }
        return instance;
    }
    public static synchronized void setInstance(Drivetrain drivetrain) {
        instance = drivetrain;
    }
    public Drivetrain(HardwareMap hwmap) {
        follower = Constants.create(hwmap);
        this.frontLeft = new NextMotor(RobotController.expansionHub(), 1);
        this.frontRight = new NextMotor(RobotController.controlHub(), 2);
        this.backLeft = new NextMotor(RobotController.expansionHub(), 0);
        this.backRight = new NextMotor(RobotController.controlHub(), 1);
        this.frontLeft.setDirection(NextMotor.Direction.REVERSE);
        this.backLeft.setDirection(NextMotor.Direction.REVERSE);
    }

    /** Uses the direction the robot is facing at START as field forward. */
    public void resetFieldHeading() {
        if (follower != null) {
            Pose current = follower.pose();
            follower.setPose(new Pose(current.x(), current.y(), Math.toRadians(180)));
        }
    }

    public void setPose(Pose pose) {
        if (follower != null) {
            follower.setPose(pose);
        }
    }

    /** Left stick translates and right stick turns the robot. */
    public void drive(Gamepad gamepad, double vel) {
        double forward = -gamepad.left_stick_y * vel;
        double right = gamepad.left_stick_x * vel;
        double clockwise = gamepad.right_stick_x * vel;

        // Pedro uses left-positive strafe and counterclockwise-positive rotation.
//            follower.manual(ManualDrive.fieldCentric(
//                    forward,
//                    -right,
//                    -clockwise,
//                    follower.pose().heading()
//            ));
        DrivePowers powers = ManualDrive.fieldCentric(
                -forward,
                right,
                -clockwise,
                follower.pose().heading()
        );
        ManualDrive.driveOrHold(follower, powers);
        follower.update();

    }

    public void stop() {
        if (follower != null) {
            follower.stop();
            ManualDrive.driveOrHold(follower, new DrivePowers(0, 0, 0));
            follower.update();
        }
    }
}
