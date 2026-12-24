package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.AimingMath;
import org.firstinspires.ftc.teamcode.subsystems.Robot;

@TeleOp
public class TurretTest extends OpMode {
    Robot robot;
    double targetPosDeg = 0;
    double increase = 0;
    double servoPos;
    @Override
    public void init() {
        robot = new Robot(hardwareMap);
        robot.turret.activate();
    }

    @Override
    public void loop() {
        increase = 10 * (gamepad1.dpadRightWasPressed()?1:(gamepad1.dpadLeftWasPressed()?-1:0));
        targetPosDeg+=increase;
        servoPos = robot.turret.degToPos(targetPosDeg);
        robot.turret.setPosition(servoPos);
        telemetry.addLine("dpad left, right");
        telemetry.addData("target posititon deg", targetPosDeg);
        telemetry.addData("target posititon pwm", servoPos);
    }
}
