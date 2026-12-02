package org.firstinspires.ftc.teamcode.examples;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import dev.easyfamily.EasyStack.Camera.EasyCamera;
import dev.easyfamily.EasyStack.drivebase.EasyMecanumDrive;
import dev.easyfamily.EasyStack.gamepad.EasyGamepad;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotor;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

@TeleOp(name = "Example Vision (Webcam)", group = "Examples")
public class VisionExamples extends EasyOpMode {

    private EasyCamera camera;
    private EasyMecanumDrive drive;
    private EasyGamepad pad;

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();

        camera = new EasyCamera(hardwareMap, "Webcam 1")
                .setColor(EasyCamera.BallColor.PURPLE)
                .setMinSize(0.01)
                .setAimGain(1.2)
                .setAimMaxPower(0.5)
                .setAimTolerance(0.05)
                .setBallDiameter(5, DistanceUnit.INCH)
                .start();

        drive = new EasyMecanumDrive(
                new EasyMotor(hardwareMap, "frontLeft"),
                new EasyMotor(hardwareMap, "frontRight"),
                new EasyMotor(hardwareMap, "backLeft"),
                new EasyMotor(hardwareMap, "backRight"));

        pad = new EasyGamepad(gamepad1);
        pad.xButton().onPress(() -> camera.setColor(EasyCamera.BallColor.GREEN));
        pad.yButton().onPress(() -> camera.setColor(EasyCamera.BallColor.PURPLE));
    }

    @Override
    public void onUpdate() {
        pad.update();
        camera.update();

        double turn = pad.rightStickX();
        if (pad.a() && camera.hasBall() && !camera.isAligned()) {
            turn = camera.getAimPower();
        }

        drive.driveRobotCentric(pad.leftStickX(), -pad.leftStickY(), turn);

        telemetry.addData("Balls seen", camera.getBallCount());
        telemetry.addData("Aligned", camera.isAligned());
        telemetry.addData("Aim error", camera.getAimError());
        telemetry.addData("Distance (in)", camera.getBallDistance(DistanceUnit.INCH));
        telemetry.addData("FPS", camera.getFps());
    }

    @Override
    public void onStop() {
        drive.stop();
        camera.stop();
    }
}
