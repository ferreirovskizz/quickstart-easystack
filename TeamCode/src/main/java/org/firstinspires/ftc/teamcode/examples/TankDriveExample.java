package org.firstinspires.ftc.teamcode.examples;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import dev.easyfamily.EasyStack.drivebase.EasyDifferentialDrive;
import dev.easyfamily.EasyStack.gamepad.EasyGamepad;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotor;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotorGroup;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

@TeleOp(name = "Example Tank Drive", group = "Examples")
public class TankDriveExample extends EasyOpMode {

    private EasyDifferentialDrive drive;
    private EasyGamepad pad;

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();

        EasyMotorGroup left = new EasyMotorGroup(
                new EasyMotor(hardwareMap, "frontLeft"),
                new EasyMotor(hardwareMap, "backLeft"));
        EasyMotorGroup right = new EasyMotorGroup(
                new EasyMotor(hardwareMap, "frontRight"),
                new EasyMotor(hardwareMap, "backRight"));

        drive = new EasyDifferentialDrive(left, right).setMaxOutput(0.9);
        pad = new EasyGamepad(gamepad1);
    }

    @Override
    public void onUpdate() {
        pad.update();

        if (pad.a()) {
            drive.tankDrive(-gamepad1.left_stick_y, -gamepad1.right_stick_y);
        } else {
            drive.arcadeDrive(-gamepad1.left_stick_y, gamepad1.right_stick_x);
        }

        telemetry.addData("Mode", pad.a() ? "Tank (A held)" : "Arcade");
    }

    @Override
    public void onStop() {
        drive.stop();
    }
}
