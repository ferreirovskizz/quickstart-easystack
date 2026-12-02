package org.firstinspires.ftc.teamcode.examples;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import dev.easyfamily.EasyStack.gamepad.EasyGamepad;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotor;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotorGroup;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotorType;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

@TeleOp(name = "Example Motors", group = "Examples")
public class MotorExamples extends EasyOpMode {

    private EasyMotor shooter;
    private EasyMotor arm;
    private EasyMotorGroup lift;
    private EasyGamepad pad;

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();

        shooter = new EasyMotor(hardwareMap, "shooter", EasyMotorType.GOBILDA_6000)
                .setVelocityPIDF(0.002, 0, 0, 0.00016)
                .floatMode();

        arm = new EasyMotor(hardwareMap, "arm", EasyMotorType.GOBILDA_312)
                .setPositionPID(0.01, 0, 0.0005)
                .setPositionLimits(0, 900)
                .brakeMode();

        lift = new EasyMotorGroup(
                new EasyMotor(hardwareMap, "liftLeft", EasyMotorType.GOBILDA_312),
                new EasyMotor(hardwareMap, "liftRight", EasyMotorType.GOBILDA_312).reverse())
                .setPositionPID(0.01, 0, 0.0005)
                .setPositionLimits(0, 1800)
                .brakeMode();

        pad = new EasyGamepad(gamepad1);
    }

    @Override
    public void onUpdate() {
        pad.update();

        if (pad.rightBumper()) {
            shooter.setRPM(3000);
        } else {
            shooter.setPower(0);
        }

        if (pad.a()) {
            arm.moveToPosition(600);
        } else if (pad.b()) {
            arm.moveToPosition(0);
        }

        if (pad.y()) {
            lift.moveToPosition(1800);
        } else if (pad.x()) {
            lift.moveToPosition(0);
        }

        telemetry.addData("Shooter RPM", shooter.getRPM());
        telemetry.addData("Shooter at speed", shooter.isAtRPM());
        telemetry.addData("Arm position", arm.getPosition());
        telemetry.addData("Arm current (A)", arm.getCurrentAmps());
        telemetry.addData("Lift position", lift.getPosition());
        telemetry.addData("Lift at target", lift.isAtPosition());
    }

    @Override
    public void onStop() {
        shooter.stop();
        arm.stop();
        lift.stop();
    }
}
