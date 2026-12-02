package org.firstinspires.ftc.teamcode.examples;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import dev.easyfamily.EasyStack.Camera.EasyLimelight;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

@TeleOp(name = "Example Limelight", group = "Examples")
public class LimelightExample extends EasyOpMode {

    private EasyLimelight limelight;

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();

        limelight = new EasyLimelight(hardwareMap, "limelight", 0)
                .setMount(10, 15, DistanceUnit.INCH)
                .setAimGain(0.03)
                .setAimMaxPower(0.4)
                .start();
    }

    @Override
    public void onUpdate() {
        limelight.update();

        telemetry.addData("Connected", limelight.isConnected());
        telemetry.addData("Has ball", limelight.hasBall());
        telemetry.addData("Ball tx / ty", limelight.getBallTx() + " / " + limelight.getBallTy());
        telemetry.addData("Aim power", limelight.getAimPower());
        telemetry.addData("Aligned", limelight.isAligned());
        telemetry.addData("Has AprilTag", limelight.hasTag());
        telemetry.addData("Tag count", limelight.getTags().size());
        telemetry.addData("Latency (ms)", limelight.getLatencyMs());
    }

    @Override
    public void onStop() {
        limelight.stop();
    }
}
