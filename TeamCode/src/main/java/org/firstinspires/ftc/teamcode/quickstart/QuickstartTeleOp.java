package org.firstinspires.ftc.teamcode.quickstart;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

import org.firstinspires.ftc.teamcode.examples.ExampleConfig;

import dev.easyfamily.EasyStack.Commands.EasyCommands;
import dev.easyfamily.EasyStack.components.EasyCommandComponent;
import dev.easyfamily.EasyStack.components.EasySubsystemComponent;
import dev.easyfamily.EasyStack.dashboard.EasyDash;
import dev.easyfamily.EasyStack.drivebase.EasyMecanumDrive;
import dev.easyfamily.EasyStack.gamepad.EasyGamepad;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotor;
import dev.easyfamily.EasyStack.hardware.Sensors.EasyRevIMU;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

@TeleOp(name = "Quickstart TeleOp", group = "Quickstart")
public class QuickstartTeleOp extends EasyOpMode {

    private final Lift lift = new Lift();
    private final Claw claw = new Claw();
    private final Flywheel flywheel = new Flywheel();

    private EasyMecanumDrive drive;
    private EasyRevIMU imu;
    private EasyGamepad driver;
    private EasyGamepad operator;

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();
        EasyMotor frontLeft = new EasyMotor(hardwareMap, "frontLeft").brakeMode();
        EasyMotor frontRight = new EasyMotor(hardwareMap, "frontRight").brakeMode();
        EasyMotor backLeft = new EasyMotor(hardwareMap, "backLeft").brakeMode();
        EasyMotor backRight = new EasyMotor(hardwareMap, "backRight").brakeMode();

        drive = new EasyMecanumDrive(frontLeft, frontRight, backLeft, backRight)
                .setMaxOutput(0.9);

        imu = new EasyRevIMU(
                hardwareMap,
                "imu",
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);

        driver = new EasyGamepad(gamepad1).setStickDeadzone(0.05f);
        operator = new EasyGamepad(gamepad2);

        addComponents(
                new EasySubsystemComponent(lift, claw, flywheel),
                new EasyCommandComponent());

        operator.yButton().onPress(lift.up());
        operator.bButton().onPress(lift.down());
        operator.aButton().onPress(claw.close());
        operator.xButton().onPress(claw.open());
        operator.rightBumperButton().whileHeld(flywheel.shoot());
        driver.startButton().onPress(EasyCommands.once(imu::reset));
    }

    @Override
    public void onUpdate() {
        driver.update();
        operator.update();

        drive.driveFieldCentric(
                driver.leftStickX(),
                -driver.leftStickY(),
                driver.rightStickX(),
                imu.getHeading(AngleUnit.RADIANS));

        EasyDash.put("Heading", imu.getHeading(AngleUnit.DEGREES));
        telemetry.addData("Heading", imu.getHeading(AngleUnit.DEGREES));
        telemetry.addData("Lift at target", lift.atTarget());
    }

    @Override
    public void onStop() {
        drive.stop();
    }
}
