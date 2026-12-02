package org.firstinspires.ftc.teamcode.examples;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import dev.easyfamily.EasyStack.gamepad.EasyGamepad;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;
import dev.easyfamily.EasyStack.util.EasyDebouncer;
import dev.easyfamily.EasyStack.util.EasyEdgeDetector;
import dev.easyfamily.EasyStack.util.EasyInterpLUT;
import dev.easyfamily.EasyStack.util.EasyLoopTimer;
import dev.easyfamily.EasyStack.util.EasyLowPassFilter;
import dev.easyfamily.EasyStack.util.EasyMathFunctions;
import dev.easyfamily.EasyStack.util.EasyMedianFilter;
import dev.easyfamily.EasyStack.util.EasyMovingAverageFilter;
import dev.easyfamily.EasyStack.util.EasySimpleKalmanFilter;
import dev.easyfamily.EasyStack.util.EasySlewRateLimiter;

@TeleOp(name = "Example Utilities", group = "Examples")
public class UtilityExamples extends EasyOpMode {

    private EasyGamepad pad;
    private final EasyLowPassFilter lowPass = new EasyLowPassFilter(0.1);
    private final EasyMedianFilter median = new EasyMedianFilter(5);
    private final EasyMovingAverageFilter average = new EasyMovingAverageFilter(10);
    private final EasySimpleKalmanFilter kalman = new EasySimpleKalmanFilter(1.0, 1.0, 0.01);
    private final EasySlewRateLimiter slew = new EasySlewRateLimiter(2.0);
    private final EasyDebouncer debouncer = new EasyDebouncer(150);
    private final EasyEdgeDetector edge = new EasyEdgeDetector();
    private final EasyLoopTimer timer = new EasyLoopTimer();
    private final EasyInterpLUT distanceToRpm = new EasyInterpLUT();

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();
        pad = new EasyGamepad(gamepad1);
        distanceToRpm.add(30, 2500);
        distanceToRpm.add(60, 3000);
        distanceToRpm.add(90, 3600);
        distanceToRpm.createLUT();
    }

    @Override
    public void onUpdate() {
        pad.update();
        timer.tick();

        double stick = -gamepad1.left_stick_y;
        double noisy = stick + (Math.random() - 0.5) * 0.2;

        telemetry.addData("Raw", noisy);
        telemetry.addData("Low pass", lowPass.calculate(noisy));
        telemetry.addData("Median", median.calculate(noisy));
        telemetry.addData("Moving average", average.calculate(noisy));
        telemetry.addData("Kalman", kalman.update(noisy));
        telemetry.addData("Slew limited", slew.calculate(stick));
        telemetry.addData("Deadband", EasyMathFunctions.applyDeadband(stick, 0.1));
        telemetry.addData("Clamped", EasyMathFunctions.clamp(stick * 2, -1, 1));
        telemetry.addData("RPM for 75 cm", distanceToRpm.get(75));

        boolean stable = debouncer.calculate(pad.a());
        edge.update(stable);
        telemetry.addData("A debounced", stable);
        telemetry.addData("A rising edge", edge.rising());
        telemetry.addData("A falling edge", edge.falling());

        telemetry.addData("Loop Hz", timer.getHz());
        telemetry.addData("Loop ms", timer.getAverageMillis());
    }
}
