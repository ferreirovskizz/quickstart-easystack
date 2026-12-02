package org.firstinspires.ftc.teamcode.examples;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import dev.easyfamily.EasyStack.components.EasyCommandComponent;
import dev.easyfamily.EasyStack.components.EasySubsystemComponent;
import dev.easyfamily.EasyStack.gamepad.EasyGamepad;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

@TeleOp(name = "Example State Subsystem", group = "Examples")
public class StateSubsystemExample extends EasyOpMode {

    private final IntakeStateMachine intake = new IntakeStateMachine();
    private EasyGamepad pad;

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();

        pad = new EasyGamepad(gamepad1);

        addComponents(
                new EasySubsystemComponent(intake),
                new EasyCommandComponent());

        pad.aButton().onPress(intake.intake());
        pad.bButton().onPress(intake.eject());
        pad.xButton().onPress(intake.idle());
    }

    @Override
    public void onUpdate() {
        pad.update();
        telemetry.addData("State", intake.getState());
        telemetry.addData("Previous state", intake.getPreviousState());
        telemetry.addData("Is intaking", intake.isIn(IntakeStateMachine.State.INTAKING));
    }
}
