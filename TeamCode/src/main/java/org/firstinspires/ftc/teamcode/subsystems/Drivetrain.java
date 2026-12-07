package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.Gamepad;
import dev.nextftc.control.drive.DriveInput;
import dev.nextftc.control.drive.MecanumKinematics;
import dev.nextftc.control.drive.MecanumWheelPowers;
import dev.nextftc.hardware.RobotController;
import dev.nextftc.hardware.actuators.NextMotor;

public class Drivetrain {
    private static Drivetrain instance;

    public final NextMotor frontLeft;
    public final NextMotor frontRight;
    public final NextMotor backLeft;
    public final NextMotor backRight;
    public Follower follower;

    private final MecanumKinematics kinematics = new MecanumKinematics();

    public static synchronized Drivetrain get() {
        if (instance == null) {
            instance = new Drivetrain();
        }
        return instance;
    }

    public static synchronized void setInstance(Drivetrain drivetrain) {
        instance = drivetrain;
    }

    public Drivetrain() {
        this(
            new NextMotor(RobotController.expansionHub(), 1),
            new NextMotor(RobotController.controlHub(), 2),
            new NextMotor(RobotController.expansionHub(), 0),
            new NextMotor(RobotController.controlHub(), 1)
        );
    }

    public Drivetrain(NextMotor frontLeft, NextMotor frontRight, NextMotor backLeft, NextMotor backRight) {
        this.frontLeft = frontLeft;
        this.frontRight = frontRight;
        this.backLeft = backLeft;
        this.backRight = backRight;

        this.frontLeft.setDirection(NextMotor.Direction.REVERSE);
        this.backLeft.setDirection(NextMotor.Direction.REVERSE);
    }
    public Drivetrain(Follower follower) {
        this();
        this.follower = follower;
    }

    /** Uses the direction the robot is facing at START as field forward. */
    public void resetFieldHeading() {
        if (follower != null) {
            follower.setPose(Pose.zero());
        }
    }

    /** Left stick translates and right stick turns the robot. */
    public void drive(Gamepad gamepad) {
        double forward = -gamepad.left_stick_y;
        double right = gamepad.left_stick_x;
        double clockwise = gamepad.right_stick_x;

        if (follower != null) {
            // Pedro uses left-positive strafe and counterclockwise-positive rotation.
//            follower.manual(ManualDrive.fieldCentric(
//                    forward,
//                    -right,
//                    -clockwise,
//                    follower.pose().heading()
//            ));
            DrivePowers powers = ManualDrive.fieldCentric(
                    forward,
                    -right,
                    -clockwise,
                    follower.pose().heading()
            );
            ManualDrive.driveOrHold(follower, powers);
            follower.update();
            return;
        }
        MecanumWheelPowers powers = kinematics.calculate(new DriveInput(
                -forward, right, clockwise
        ));
        frontLeft.setThrottle(powers.getFrontLeft());
        frontRight.setThrottle(powers.getFrontRight());
        backLeft.setThrottle(powers.getBackLeft());
        backRight.setThrottle(powers.getBackRight());
    }

    public void stop() {
        if (follower != null) {return;}
        frontLeft.setThrottle(0.0);
        frontRight.setThrottle(0.0);
        backLeft.setThrottle(0.0);
        backRight.setThrottle(0.0);
    }
}
