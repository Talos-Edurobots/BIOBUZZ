package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Robot;

@TeleOp
public class CalibrateTurret extends OpMode {
    Robot robot;
    double pos = 0.5;
    static final double FINE_STEP = 0.002; // (0.0005) 1 μs step (0.175 deg on a 1:1 drive) on axon tweaked
//    on default axon set to 0.001
//     on gobilda 0.002
    @Override
    public void init() {
        robot = new Robot(hardwareMap);
        robot.turret.activate();
    }

    @Override
    public void loop() {
        if (gamepad1.dpadUpWasPressed()) {
            pos += FINE_STEP;
        } else if (gamepad1.dpadDownWasPressed()) {
            pos -= FINE_STEP;
        }
        if (gamepad1.dpadLeftWasPressed()) {
            pos -= 0.01;
        } else if (gamepad1.dpad_right) {
            pos += 0.01;
        }
        if (gamepad1.rightBumperWasPressed()) {
            pos += 0.1;
        } else if (gamepad1.leftBumperWasPressed()) {
            pos -= 0.1;
        }
        telemetry.addData("Position", "%.4f", pos);
        telemetry.addData("Turret tolerance (power)", robot.turret.getServo().getCacheTolerance());
        telemetry.addLine("Press D-pad up/down to change position by 0.FINE_STEP");
        telemetry.addLine("Press D-pad left/right to change position by 0.01");
        telemetry.update();
        robot.turret.setPosition(pos);
    }
}
