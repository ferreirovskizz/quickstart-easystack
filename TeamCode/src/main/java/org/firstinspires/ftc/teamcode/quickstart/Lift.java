package org.firstinspires.ftc.teamcode.quickstart;

import com.qualcomm.robotcore.hardware.HardwareMap;

import dev.easyfamily.EasyStack.Commands.EasyCommand;
import dev.easyfamily.EasyStack.Commands.EasyCommands;
import dev.easyfamily.EasyStack.dashboard.EasyDash;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotor;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotorType;
import dev.easyfamily.EasyStack.subsytem.EasySubsystemBase;

public class Lift extends EasySubsystemBase {

    public static final double LOW = 0;
    public static final double HIGH = 1800;
    private static final double TOLERANCE = 25;

    private EasyMotor motor;
    private double target = LOW;

    @Override
    public void init(HardwareMap hardwareMap) {
        motor = new EasyMotor(hardwareMap, "lift", EasyMotorType.GOBILDA_312)
                .setPositionPID(0.01, 0, 0.0005)
                .setPositionLimits(LOW, HIGH)
                .brakeMode();
    }

    @Override
    public void loop() {
        motor.moveToPosition(target);
        EasyDash.put("Lift target", target);
    }

    public boolean atTarget() {
        return Math.abs(motor.getPosition() - target) < TOLERANCE;
    }

    public EasyCommand goTo(double ticks) {
        return runOnce(() -> target = ticks)
                .andThen(EasyCommands.waitUntil(this::atTarget));
    }

    public EasyCommand up() {
        return goTo(HIGH);
    }

    public EasyCommand down() {
        return goTo(LOW);
    }
}
