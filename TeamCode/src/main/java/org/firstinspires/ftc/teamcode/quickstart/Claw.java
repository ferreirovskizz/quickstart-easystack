package org.firstinspires.ftc.teamcode.quickstart;

import com.qualcomm.robotcore.hardware.HardwareMap;

import dev.easyfamily.EasyStack.Commands.EasyCommand;
import dev.easyfamily.EasyStack.hardware.Servo.EasyServo;
import dev.easyfamily.EasyStack.subsytem.EasySubsystemBase;

public class Claw extends EasySubsystemBase {

    private EasyServo servo;

    @Override
    public void init(HardwareMap hardwareMap) {
        servo = new EasyServo(hardwareMap, "claw")
                .setLimits(0.2, 0.8)
                .addState("OPEN", 0.0)
                .addState("CLOSED", 1.0);
        servo.setState("OPEN");
    }

    public EasyCommand open() {
        return runOnce(() -> servo.setState("OPEN"));
    }

    public EasyCommand close() {
        return runOnce(() -> servo.setState("CLOSED"));
    }
}
