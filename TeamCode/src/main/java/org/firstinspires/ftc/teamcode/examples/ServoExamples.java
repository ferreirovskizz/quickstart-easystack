package org.firstinspires.ftc.teamcode.examples;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import dev.easyfamily.EasyStack.gamepad.EasyGamepad;
import dev.easyfamily.EasyStack.hardware.Servo.EasyCRServo;
import dev.easyfamily.EasyStack.hardware.Servo.EasyServo;
import dev.easyfamily.EasyStack.hardware.Servo.EasyServoGroup;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

@TeleOp(name = "Example Servos", group = "Examples")
public class ServoExamples extends EasyOpMode {

    private EasyServo claw;
    private EasyServoGroup wrist;
    private EasyCRServo intake;
    private EasyGamepad pad;

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();

        claw = new EasyServo(hardwareMap, "claw")
                .setLimits(0.2, 0.8)
                .addState("OPEN", 0.0)
                .addState("CLOSED", 1.0);

        wrist = new EasyServoGroup(
                new EasyServo(hardwareMap, "wristLeft"),
                new EasyServo(hardwareMap, "wristRight").reverse())
                .setAngleRange(300);

        intake = new EasyCRServo(hardwareMap, "intakeServo");

        pad = new EasyGamepad(gamepad1);

        pad.aButton().onPress(() -> claw.setState("CLOSED"));
        pad.bButton().onPress(() -> claw.setState("OPEN"));
        pad.xButton().onPress(() -> wrist.setAngle(90));
        pad.yButton().onPress(() -> wrist.setAngle(0));
    }

    @Override
    public void onUpdate() {
        pad.update();

        if (pad.rightBumper()) {
            intake.setPower(1.0);
        } else if (pad.leftBumper()) {
            intake.setPower(-1.0);
        } else {
            intake.stop();
        }

        telemetry.addData("Claw position", claw.getPosition());
        telemetry.addData("Wrist angle", wrist.getAngle());
        telemetry.addData("Intake power", intake.getPower());
    }
}
