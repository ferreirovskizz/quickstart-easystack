package org.firstinspires.ftc.teamcode.examples;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import dev.easyfamily.EasyStack.gamepad.EasyGamepad;
import dev.easyfamily.EasyStack.hardware.Sensors.EasyDigitalDevice;
import dev.easyfamily.EasyStack.hardware.Sensors.EasyRevColorSensor;
import dev.easyfamily.EasyStack.hardware.Sensors.EasyRevDistanceSensor;
import dev.easyfamily.EasyStack.hardware.Sensors.EasyRevIMU;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

@TeleOp(name = "Example Sensors", group = "Examples")
public class SensorExamples extends EasyOpMode {

    private EasyRevIMU imu;
    private EasyRevDistanceSensor distance;
    private EasyRevColorSensor color;
    private EasyDigitalDevice touch;
    private EasyGamepad pad;

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();

        imu = new EasyRevIMU(
                hardwareMap,
                "imu",
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);
        distance = new EasyRevDistanceSensor(hardwareMap, "distance");
        color = new EasyRevColorSensor(hardwareMap, "color");
        touch = new EasyDigitalDevice(hardwareMap, "touch").setInverted(true);
        pad = new EasyGamepad(gamepad1);

        pad.aButton().onPress(() -> imu.reset());
    }

    @Override
    public void onUpdate() {
        pad.update();
        touch.update();

        telemetry.addData("Heading (deg)", imu.getHeading(AngleUnit.DEGREES));
        telemetry.addData("Pitch (deg)", imu.getPitch(AngleUnit.DEGREES));
        telemetry.addData("Roll (deg)", imu.getRoll(AngleUnit.DEGREES));
        telemetry.addData("Turn rate (deg/s)", imu.getAngularVelocity(AngleUnit.DEGREES));
        telemetry.addData("Stationary", imu.isStationary(2, AngleUnit.DEGREES));

        telemetry.addData("Distance (cm)", distance.getDistance(DistanceUnit.CM));

        telemetry.addData("Color", color.getDominantColor());
        telemetry.addData("Red / Green / Blue", color.red() + " / " + color.green() + " / " + color.blue());
        telemetry.addData("Hue", color.getHue());
        telemetry.addData("Is yellow", color.isYellow());

        telemetry.addData("Touch pressed", touch.getState());
    }
}
