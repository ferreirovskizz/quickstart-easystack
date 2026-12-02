package org.firstinspires.ftc.teamcode.examples;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import java.util.List;

import dev.easyfamily.EasyStack.dashboard.EasyDash;
import dev.easyfamily.EasyStack.geometry.EasyPose2d;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;
import dev.easyfamily.EasyStack.spline.EasyPoseWithCurvature;
import dev.easyfamily.EasyStack.spline.EasyQuinticHermiteSpline;
import dev.easyfamily.EasyStack.spline.EasySplineParameterizer;

@TeleOp(name = "Example Spline", group = "Examples")
public class SplineExample extends EasyOpMode {

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();

        EasyQuinticHermiteSpline spline = EasyQuinticHermiteSpline.fromPoses(
                new EasyPose2d(0, 0, 0),
                new EasyPose2d(48, 24, Math.toRadians(90)));

        List<EasyPoseWithCurvature> points = EasySplineParameterizer.parameterize(spline, 0.5, 0.5, 0.1);

        double[] line = new double[points.size() * 2];
        for (int i = 0; i < points.size(); i++) {
            line[i * 2] = points.get(i).pose.getX();
            line[i * 2 + 1] = points.get(i).pose.getY();
        }
        EasyDash.polyline("Spline", line, "#5fd39a");

        telemetry.addData("Points", points.size());
        telemetry.addData("Midpoint", spline.getPoint(0.5).pose);
        telemetry.addData("Midpoint curvature", spline.getPoint(0.5).curvature);
        telemetry.update();
    }

    @Override
    public void onUpdate() {
    }
}
