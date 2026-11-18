package org.firstinspires.ftc.teamcode.quickstart;

import com.qualcomm.robotcore.hardware.HardwareMap;

import dev.easyfamily.EasyStack.Commands.EasyCommand;
import dev.easyfamily.EasyStack.dashboard.EasyDash;
import dev.easyfamily.EasyStack.dashboard.EasyTunable;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotor;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotorType;
import dev.easyfamily.EasyStack.subsytem.EasySubsystemBase;

public class Flywheel extends EasySubsystemBase {

    @EasyTunable
    public static double TARGET_RPM = 3000;

    private EasyMotor motor;
    private double targetRpm = 0;

    @Override
    public void init(HardwareMap hardwareMap) {
        motor = new EasyMotor(hardwareMap, "flywheel", EasyMotorType.GOBILDA_6000)
                .setVelocityPIDF(0.002, 0, 0, 0.0004)
                .floatMode();
        EasyDash.tunables(Flywheel.class);
    }

    @Override
    public void loop() {
        if (targetRpm > 0) {
            motor.setRPM(targetRpm);
        } else {
            motor.setPower(0);
        }
        EasyDash.put("Flywheel RPM", motor.getRPM());
    }

    public boolean atSpeed() {
        return motor.isAtRPM();
    }

    public EasyCommand shoot() {
        return runEnd(() -> targetRpm = TARGET_RPM, () -> targetRpm = 0);
    }
}
