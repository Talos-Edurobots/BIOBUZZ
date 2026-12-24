package org.firstinspires.ftc.teamcode.subsystems;

import dev.nextftc.hardware.RobotController;
import dev.nextftc.hardware.actuators.NextServo;

public class Turret {
    private static Turret instance;

    private final NextServo servo;
    private double targetPosition = 0.5;
    static final double ANGLE_RANGE = 300.0;     // Axon MK2 in Full Range Servo mode (500-2500 us) 300 for gobilda
    static final double FACE_FRONT_POS = 0.4893;   // Calibrated setPosition() value when turret faces 0 deg
    static final double GEAR_RATIO = 1.0;        // Servo rotations per 1 turret rotation
    static final double DIRECTION = -1.0;         // +1.0 if positive deg increases setPosition(), -1.0 if reversed (rarely tweaked)

    static final double MIN_POS = 0;          // Software stop matching your left limit
    static final double MAX_POS = 1;          // Software stop matching your right limit
    private boolean active = true;

    public static synchronized Turret get() {
        if (instance == null) {
            instance = new Turret();
        }
        return instance;
    }

    public static synchronized void setInstance(Turret turret) {
        instance = turret;
    }

    public Turret() {
        this(new NextServo(RobotController.controlHub(), 1, 0.002));
    }

    public Turret(NextServo servo) {
        this.servo = servo;
        servo.setPwmRange(500.0, 2500.0);
    }

    /** Enables PWM and commands the servo to its last selected position. */
    public void activate() {
        servo.enable();
        active = true;
        servo.setPosition(targetPosition);
    }

    /** Disables the servo's PWM signal. It may no longer hold its position. */
    public void deactivate() {
        servo.disable();
        active = false;
    }

    /** Sets a target position in the range [0.0, 1.0]. */
    public void setPosition(double position) {
        targetPosition = clampPosition(position);
        servo.setPosition(targetPosition);
    }

    public void adjustPosition(double change) {
        setPosition(targetPosition + change);
    }

    public double getTargetPosition() {
        return targetPosition;
    }

    /** Returns whether this subsystem has enabled the servo's PWM output. */
    public boolean isActive() {
        return active;
    }

    private double clampPosition(double position) {
        return Math.max(0.0, Math.min(1.0, position));
    }
    public double degToPos(double deg) {
        double rawPos = FACE_FRONT_POS + DIRECTION * ((deg * GEAR_RATIO) / ANGLE_RANGE);
        return Math.max(MIN_POS, Math.min(MAX_POS, rawPos));
    }
    public NextServo getServo() {
        return servo;
    }
}
