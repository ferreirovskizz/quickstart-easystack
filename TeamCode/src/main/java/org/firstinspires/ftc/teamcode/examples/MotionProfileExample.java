package org.firstinspires.ftc.teamcode.examples;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import dev.easyfamily.EasyStack.Commands.EasyCommand;
import dev.easyfamily.EasyStack.Commands.EasyTrapezoidProfileCommand;
import dev.easyfamily.EasyStack.components.EasyCommandComponent;
import dev.easyfamily.EasyStack.control.EasyPIDController;
import dev.easyfamily.EasyStack.gamepad.EasyGamepad;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotor;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotorType;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;
import dev.easyfamily.EasyStack.trajectory.EasyTrapezoidProfile;

@TeleOp(name = "Example Motion Profile", group = "Examples")
public class MotionProfileExample extends EasyOpMode {

    private EasyMotor arm;
    private EasyGamepad pad;
    private final EasyPIDController pid = new EasyPIDController(0.01, 0, 0.0002);

    private double setpoint = 0;

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();

        arm = new EasyMotor(hardwareMap, "arm", EasyMotorType.GOBILDA_312).brakeMode();
        pad = new EasyGamepad(gamepad1);

        addComponents(new EasyCommandComponent());

        EasyTrapezoidProfile profile = new EasyTrapezoidProfile(
                new EasyTrapezoidProfile.Constraints(1200, 2400),
                new EasyTrapezoidProfile.State(600, 0),
                new EasyTrapezoidProfile.State(0, 0));
        telemetry.addData("Profile time (s)", profile.totalTime());
        telemetry.update();

        EasyCommand toHigh = new EasyTrapezoidProfileCommand(
                () -> arm.getPosition(),
                () -> 600,
                1200,
                2400,
                (position, velocity) -> setpoint = position);

        EasyCommand toLow = new EasyTrapezoidProfileCommand(
                () -> arm.getPosition(),
                () -> 0,
                1200,
                2400,
                (position, velocity) -> setpoint = position);

        pad.aButton().onPress(toHigh);
        pad.bButton().onPress(toLow);
    }

    @Override
    public void onUpdate() {
        pad.update();

        pid.setTargetPosition(setpoint);
        arm.setPower(pid.calculate(arm.getPosition()));

        telemetry.addData("Setpoint", setpoint);
        telemetry.addData("Position", arm.getPosition());
    }

    @Override
    public void onStop() {
        arm.stop();
    }
}
