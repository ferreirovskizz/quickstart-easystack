package org.firstinspires.ftc.teamcode.examples;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import java.util.HashMap;
import java.util.Map;

import dev.easyfamily.EasyStack.Commands.EasyAxisCommand;
import dev.easyfamily.EasyStack.Commands.EasyCommand;
import dev.easyfamily.EasyStack.Commands.EasyCommands;
import dev.easyfamily.EasyStack.Commands.EasyMecanumDriveCommand;
import dev.easyfamily.EasyStack.Commands.EasyPulseCommand;
import dev.easyfamily.EasyStack.Commands.EasyRampCommand;
import dev.easyfamily.EasyStack.Commands.EasySelectCommand;
import dev.easyfamily.EasyStack.Commands.EasyTelemetryCommand;
import dev.easyfamily.EasyStack.Commands.EasyWaitUntilStableCommand;
import dev.easyfamily.EasyStack.components.EasyCommandComponent;
import dev.easyfamily.EasyStack.drivebase.EasyMecanumDrive;
import dev.easyfamily.EasyStack.gamepad.EasyGamepad;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotor;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotorType;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

@TeleOp(name = "Example Advanced Commands", group = "Examples")
public class AdvancedCommandExamples extends EasyOpMode {

    private EasyMecanumDrive drive;
    private EasyMotor shooter;
    private EasyGamepad pad;
    private String selected = "NEAR";

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();

        drive = new EasyMecanumDrive(
                new EasyMotor(hardwareMap, "frontLeft"),
                new EasyMotor(hardwareMap, "frontRight"),
                new EasyMotor(hardwareMap, "backLeft"),
                new EasyMotor(hardwareMap, "backRight"));
        shooter = new EasyMotor(hardwareMap, "shooter", EasyMotorType.GOBILDA_6000)
                .setVelocityPIDF(0.002, 0, 0, 0.00016);
        pad = new EasyGamepad(gamepad1);

        addComponents(new EasyCommandComponent());

        EasyCommand driveCommand = new EasyMecanumDriveCommand(
                () -> -gamepad1.left_stick_y,
                () -> gamepad1.left_stick_x,
                () -> gamepad1.right_stick_x,
                (fl, fr, bl, br) -> drive.driveWithMotorPowers(fl, fr, bl, br));

        EasyCommand axis = new EasyAxisCommand(
                () -> gamepad1.right_trigger,
                0.05,
                value -> shooter.setPower(value));

        EasyCommand ramp = new EasyRampCommand(0, 1, 1500, value -> shooter.setPower(value));

        EasyCommand pulse = new EasyPulseCommand(
                () -> shooter.setPower(1.0),
                () -> shooter.setPower(0),
                400);

        EasyCommand stable = new EasyWaitUntilStableCommand(() -> shooter.isAtRPM(), 250);

        Map<String, EasyCommand> shots = new HashMap<>();
        shots.put("NEAR", EasyCommands.once(() -> shooter.setRPM(2500)));
        shots.put("FAR", EasyCommands.once(() -> shooter.setRPM(3600)));
        EasyCommand select = new EasySelectCommand<>(shots, () -> selected);

        EasyCommand telemetryLine = new EasyTelemetryCommand(telemetry, "Shooter RPM", () -> shooter.getRPM());

        driveCommand.schedule();
        telemetryLine.schedule();

        pad.aButton().onPress(ramp);
        pad.bButton().onPress(pulse);
        pad.xButton().onPress(select.andThen(stable));
        pad.yButton().onPress(() -> selected = selected.equals("NEAR") ? "FAR" : "NEAR");
        pad.rightBumperButton().whileHeld(axis);
    }

    @Override
    public void onUpdate() {
        pad.update();
        telemetry.addData("Selected shot", selected);
    }

    @Override
    public void onStop() {
        drive.stop();
        shooter.stop();
    }
}
