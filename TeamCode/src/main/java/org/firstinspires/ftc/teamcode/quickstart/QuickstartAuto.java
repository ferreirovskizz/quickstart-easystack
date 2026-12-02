package org.firstinspires.ftc.teamcode.quickstart;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.examples.ExampleConfig;

import dev.easyfamily.EasyStack.Commands.EasyCommands;
import dev.easyfamily.EasyStack.components.EasyCommandComponent;
import dev.easyfamily.EasyStack.components.EasySubsystemComponent;
import dev.easyfamily.EasyStack.drivebase.EasyMecanumDrive;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotor;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

@Autonomous(name = "Quickstart Auto", group = "Quickstart")
public class QuickstartAuto extends EasyOpMode {

    private final Lift lift = new Lift();
    private final Claw claw = new Claw();

    private EasyMecanumDrive drive;

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();
        drive = new EasyMecanumDrive(
                new EasyMotor(hardwareMap, "frontLeft"),
                new EasyMotor(hardwareMap, "frontRight"),
                new EasyMotor(hardwareMap, "backLeft"),
                new EasyMotor(hardwareMap, "backRight"));

        addComponents(
                new EasySubsystemComponent(lift, claw),
                new EasyCommandComponent());
    }

    @Override
    public void onStart() {
        EasyCommands.sequence(
                claw.close(),
                EasyCommands.runFor(1200, () -> drive.driveRobotCentric(0, 0.5, 0)),
                EasyCommands.once(drive::stop),
                lift.up(),
                claw.open(),
                EasyCommands.waitMs(500),
                lift.down()
        ).schedule();
    }

    @Override
    public void onUpdate() {
        telemetry.addData("Lift at target", lift.atTarget());
    }

    @Override
    public void onStop() {
        drive.stop();
    }
}
