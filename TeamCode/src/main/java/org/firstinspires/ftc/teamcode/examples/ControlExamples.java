package org.firstinspires.ftc.teamcode.examples;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import dev.easyfamily.EasyStack.control.EasyBangBangController;
import dev.easyfamily.EasyStack.control.EasyPIDController;
import dev.easyfamily.EasyStack.control.EasyPIDFController;
import dev.easyfamily.EasyStack.control.EasySquIDFController;
import dev.easyfamily.EasyStack.control.wpiLibControllers.EasyArmFeedforward;
import dev.easyfamily.EasyStack.control.wpiLibControllers.EasyElevatorFeedforward;
import dev.easyfamily.EasyStack.control.wpiLibControllers.EasyProfiledPID;
import dev.easyfamily.EasyStack.control.wpiLibControllers.EasySimpleMotorFeedforward;
import dev.easyfamily.EasyStack.feedforward.EasyFFController;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotor;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotorType;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;
import dev.easyfamily.EasyStack.trajectory.EasyTrapezoidProfileEx;

@TeleOp(name = "Example Control", group = "Examples")
public class ControlExamples extends EasyOpMode {

    private static final double TARGET = 480;

    private EasyMotor arm;

    private final EasyPIDController pid = new EasyPIDController(0.01, 0, 0.0002).setTolerance(15);
    private final EasyPIDFController pidf = new EasyPIDFController(0.01, 0, 0.0002, 0.05);
    private final EasyBangBangController bangBang = new EasyBangBangController(20);
    private final EasySquIDFController squid = new EasySquIDFController(0.02, 0, 0.0002, 0);
    private final EasyProfiledPID profiled =
            new EasyProfiledPID(0.01, 0, 0.0002, new EasyTrapezoidProfileEx.Constraints(1500, 3000));

    private final EasyArmFeedforward armFF = new EasyArmFeedforward(0.02, 0.15, 0.0004);
    private final EasyElevatorFeedforward elevatorFF = new EasyElevatorFeedforward(0.02, 0.1, 0.0004);
    private final EasySimpleMotorFeedforward simpleFF = new EasySimpleMotorFeedforward(0.02, 0.0004);
    private final EasyFFController velocityFF = new EasyFFController(0.02, 0.0004);

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();

        arm = new EasyMotor(hardwareMap, "arm", EasyMotorType.GOBILDA_312).brakeMode();

        pid.setTargetPosition(TARGET);
        pidf.setTargetPosition(TARGET);
        bangBang.setSetpoint(TARGET);
        squid.setTargetPosition(TARGET);
        profiled.setGoal(TARGET);
    }

    @Override
    public void onUpdate() {
        double position = arm.getPosition();

        double output = pid.calculate(position);
        arm.setPower(output);

        telemetry.addData("Position", position);
        telemetry.addData("PID output", output);
        telemetry.addData("PIDF output", pidf.calculate(position));
        telemetry.addData("Bang-bang output", bangBang.calculate(position));
        telemetry.addData("SquID output", squid.calculate(position));
        telemetry.addData("Profiled PID output", profiled.calculate(position));
        telemetry.addData("PID at target", pid.atTarget());

        telemetry.addData("Arm FF", armFF.calculate(0.5, 0));
        telemetry.addData("Elevator FF", elevatorFF.calculate(0));
        telemetry.addData("Simple motor FF", simpleFF.calculate(1000));
        telemetry.addData("Velocity FF", velocityFF.calculate(1000));
    }

    @Override
    public void onStop() {
        arm.stop();
    }
}
