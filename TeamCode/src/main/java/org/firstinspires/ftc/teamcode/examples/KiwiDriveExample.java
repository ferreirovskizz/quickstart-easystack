package org.firstinspires.ftc.teamcode.examples;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

import dev.easyfamily.EasyStack.drivebase.EasyHolonomicDrive;
import dev.easyfamily.EasyStack.gamepad.EasyGamepad;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotor;
import dev.easyfamily.EasyStack.hardware.Sensors.EasyRevIMU;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

@TeleOp(name = "Example Kiwi Drive", group = "Examples")
public class KiwiDriveExample extends EasyOpMode {

    private EasyHolonomicDrive drive;
    private EasyRevIMU imu;
    private EasyGamepad pad;

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();

        drive = new EasyHolonomicDrive(
                new EasyMotor(hardwareMap, "left"),
                new EasyMotor(hardwareMap, "right"),
                new EasyMotor(hardwareMap, "slide"));

        imu = new EasyRevIMU(
                hardwareMap,
                "imu",
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);

        pad = new EasyGamepad(gamepad1).setStickDeadzone(0.05f);
        pad.startButton().onPress(() -> imu.reset());
    }

    @Override
    public void onUpdate() {
        pad.update();

        drive.driveFieldCentric(
                pad.leftStickX(),
                -pad.leftStickY(),
                pad.rightStickX(),
                imu.getHeading(AngleUnit.RADIANS));
    }

    @Override
    public void onStop() {
        drive.stop();
    }
}
