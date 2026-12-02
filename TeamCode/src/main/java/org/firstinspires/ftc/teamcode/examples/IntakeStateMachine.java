package org.firstinspires.ftc.teamcode.examples;

import com.qualcomm.robotcore.hardware.HardwareMap;

import dev.easyfamily.EasyStack.Commands.EasyCommand;
import dev.easyfamily.EasyStack.dashboard.EasyDash;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotor;
import dev.easyfamily.EasyStack.subsytem.EasyStateSubsystem;

public class IntakeStateMachine extends EasyStateSubsystem<IntakeStateMachine.State> {

    public enum State {
        IDLE,
        INTAKING,
        EJECTING
    }

    private EasyMotor motor;

    public IntakeStateMachine() {
        super(State.IDLE);
    }

    @Override
    public void init(HardwareMap hardwareMap) {
        motor = new EasyMotor(hardwareMap, "intake");
    }

    @Override
    public void loop() {
        switch (getState()) {
            case INTAKING:
                motor.setPower(1.0);
                break;
            case EJECTING:
                motor.setPower(-1.0);
                break;
            default:
                motor.setPower(0);
                break;
        }
        EasyDash.put("Intake state", getState().name());
    }

    public EasyCommand intake() {
        return setStateCommand(State.INTAKING);
    }

    public EasyCommand eject() {
        return setStateCommand(State.EJECTING);
    }

    public EasyCommand idle() {
        return setStateCommand(State.IDLE);
    }
}
