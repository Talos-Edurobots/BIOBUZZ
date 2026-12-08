package org.firstinspires.ftc.teamcode.subsystems;

import dev.nextftc.hardware.RobotController;
import dev.nextftc.hardware.actuators.NextServo;

public class Flower {
    public enum State { ACTIVE, INACTIVE, SHOOTING }

    private static final int SERVO_PORT_1 = 3;
    private static final int SERVO_PORT_2 = 5;
    private static final double ACTIVE_POSITION = 1;
    private static final double INACTIVE_POSITION = 0.5;
    private static Flower instance;

    private final NextServo servo1, servo2;
    private State state = State.INACTIVE;
    private double targetPosition = INACTIVE_POSITION;
    private boolean pwmEnabled = true;

    public static synchronized Flower get() {
        if (instance == null) {
            instance = new Flower();
        }
        return instance;
    }

    public Flower() {
        this(new NextServo(RobotController.controlHub(), SERVO_PORT_1), new NextServo(RobotController.expansionHub(), SERVO_PORT_2));
    }

    public Flower(NextServo servo1, NextServo servo2) {
        if (servo1 == null) throw new IllegalArgumentException("servo must not be null");
        if (servo2 == null) throw new IllegalArgumentException("servo must not be null");
        this.servo2 = servo2;
        this.servo1 = servo1;
    }

    public void activate() {
        setPosition(ACTIVE_POSITION);
        state = State.ACTIVE;
    }

    public void deactivate() {
        setPosition(INACTIVE_POSITION);
        state = State.INACTIVE;
    }

    public void shooting() {
        setPosition(0.7);
        state = State.SHOOTING;
    }

    public void toggle() {
        if (state == State.ACTIVE) deactivate();
        else activate();
    }

    public State getState() {
        return state;
    }

    public void enablePwm() {
        servo1.enable();
        servo2.enable();
        pwmEnabled = true;
        servo1.setPosition(targetPosition);
        servo2.setPosition(targetPosition);
    }

    public void disablePwm() {
        servo1.disable();
        servo2.disable();
        pwmEnabled = false;
    }

    public void setPosition(double position) {
        if (!Double.isFinite(position)) throw new IllegalArgumentException("position must be finite");
        targetPosition = Math.max(0.0, Math.min(1.0, position));
        if (pwmEnabled) servo1.setPosition(targetPosition);
        if (pwmEnabled) servo2.setPosition(targetPosition);
    }

    public void changePosition(double change) {
        setPosition(targetPosition + change);
    }
}
