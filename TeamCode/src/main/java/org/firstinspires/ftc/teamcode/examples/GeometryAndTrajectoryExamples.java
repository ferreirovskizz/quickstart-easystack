package org.firstinspires.ftc.teamcode.examples;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import java.util.Arrays;

import dev.easyfamily.EasyStack.dashboard.EasyDash;
import dev.easyfamily.EasyStack.geometry.EasyPose2d;
import dev.easyfamily.EasyStack.geometry.EasyRotation2d;
import dev.easyfamily.EasyStack.geometry.EasyTranslation2d;
import dev.easyfamily.EasyStack.geometry.EasyVector2d;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;
import dev.easyfamily.EasyStack.trajectory.EasyTrajectory;
import dev.easyfamily.EasyStack.trajectory.EasyTrajectoryConfig;
import dev.easyfamily.EasyStack.trajectory.EasyTrajectoryGenerator;
import dev.easyfamily.EasyStack.trajectory.constraint.EasyCentripetalAccelerationConstraint;
import dev.easyfamily.EasyStack.trajectory.constraint.EasyMaxVelocityConstraint;

@TeleOp(name = "Example Geometry and Trajectory", group = "Examples")
public class GeometryAndTrajectoryExamples extends EasyOpMode {

    private EasyTrajectory path;

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();

        EasyPose2d start = new EasyPose2d(0, 0, 0);
        EasyPose2d scoring = new EasyPose2d(36, 24, EasyRotation2d.fromDegrees(45));
        EasyTranslation2d offset = new EasyTranslation2d(10, 5);
        EasyVector2d velocity = new EasyVector2d(12, 6);

        telemetry.addData("Distance start to scoring", start.getDistance(scoring));
        telemetry.addData("Scoring heading (deg)", scoring.getRotation().getDegrees());
        telemetry.addData("Offset length", offset.getNorm());
        telemetry.addData("Velocity direction (rad)", velocity.angle());
        telemetry.addData("Halfway pose", start.interpolate(scoring, 0.5));

        EasyTrajectoryConfig config = new EasyTrajectoryConfig(40, 60)
                .addConstraint(new EasyCentripetalAccelerationConstraint(50))
                .addConstraint(new EasyMaxVelocityConstraint(35));

        path = EasyTrajectoryGenerator.generate(Arrays.asList(
                start,
                new EasyPose2d(20, 0, 0),
                scoring), config);

        EasyDash.trajectory("Scoring path", path);
        telemetry.addData("Trajectory time (s)", path.getTotalTime());
        telemetry.update();
    }

    @Override
    public void onUpdate() {
        double time = Math.min(getRuntime(), path.getTotalTime());
        EasyTrajectory.State state = path.sample(time);
        telemetry.addData("Time", time);
        telemetry.addData("Sampled pose", state.pose);
        telemetry.addData("Sampled velocity", state.velocity);
    }
}
