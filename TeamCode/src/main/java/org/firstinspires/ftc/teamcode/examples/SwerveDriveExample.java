package org.firstinspires.ftc.teamcode.examples;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import dev.easyfamily.EasyStack.drivebase.swerve.EasyChassisSpeed;
import dev.easyfamily.EasyStack.drivebase.swerve.coaxial.EasySwerveDrivetrain;
import dev.easyfamily.EasyStack.drivebase.swerve.coaxial.EasySwerveModule;
import dev.easyfamily.EasyStack.gamepad.EasyGamepad;
import dev.easyfamily.EasyStack.geometry.EasyVector2d;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotor;
import dev.easyfamily.EasyStack.hardware.Servo.EasyAbsoluteAnalogEncoder;
import dev.easyfamily.EasyStack.hardware.Servo.EasyCRServo;
import dev.easyfamily.EasyStack.control.EasyPIDCoefficients;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

@TeleOp(name = "Example Swerve Drive", group = "Examples")
public class SwerveDriveExample extends EasyOpMode {

    private static final double TRACK_WIDTH = 14;
    private static final double WHEEL_BASE = 14;
    private static final double MAX_SPEED = 50;
    private static final double MAX_TURN = 3;

    private EasySwerveDrivetrain drive;
    private EasyGamepad pad;

    private EasySwerveModule module(String name, double x, double y) {
        EasyAbsoluteAnalogEncoder encoder = new EasyAbsoluteAnalogEncoder(hardwareMap, name + "Encoder");
        EasyCRServo steering = new EasyCRServo(hardwareMap, name + "Steer")
                .setPositionalControl(encoder, new EasyPIDCoefficients(0.6, 0, 0.02), 0.02);
        EasyMotor wheel = new EasyMotor(hardwareMap, name + "Drive");
        return new EasySwerveModule(wheel, steering, new EasyVector2d(x, y), MAX_SPEED);
    }

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();

        double halfLength = WHEEL_BASE / 2;
        double halfWidth = TRACK_WIDTH / 2;

        drive = new EasySwerveDrivetrain(
                TRACK_WIDTH,
                WHEEL_BASE,
                MAX_SPEED,
                module("frontRight", halfLength, -halfWidth),
                module("frontLeft", halfLength, halfWidth),
                module("backLeft", -halfLength, halfWidth),
                module("backRight", -halfLength, -halfWidth));

        pad = new EasyGamepad(gamepad1).setStickDeadzone(0.05f);
    }

    @Override
    public void onUpdate() {
        pad.update();

        if (pad.b()) {
            drive.updateWithXLock();
        } else {
            drive.updateWithTargetVelocity(new EasyChassisSpeed(
                    -pad.leftStickY() * MAX_SPEED,
                    -pad.leftStickX() * MAX_SPEED,
                    -pad.rightStickX() * MAX_TURN));
        }

        telemetry.addData("Mode", pad.b() ? "X lock (B held)" : "Driving");
        telemetry.addData("Front right angle error", drive.getModule(0).getAngleError());
    }

    @Override
    public void onStop() {
        drive.stop();
    }
}
