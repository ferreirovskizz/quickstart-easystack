package org.firstinspires.ftc.teamcode.examples;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.quickstart.Claw;
import org.firstinspires.ftc.teamcode.quickstart.Flywheel;
import org.firstinspires.ftc.teamcode.quickstart.Lift;

import dev.easyfamily.EasyStack.Commands.EasyCommand;
import dev.easyfamily.EasyStack.Commands.EasyCommands;
import dev.easyfamily.EasyStack.Commands.EasyRoutine;
import dev.easyfamily.EasyStack.components.EasyCommandComponent;
import dev.easyfamily.EasyStack.components.EasySubsystemComponent;
import dev.easyfamily.EasyStack.gamepad.EasyGamepad;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

@TeleOp(name = "Example Commands", group = "Examples")
public class CommandExamples extends EasyOpMode {

    private final Lift lift = new Lift();
    private final Claw claw = new Claw();
    private final Flywheel flywheel = new Flywheel();

    private EasyGamepad pad;
    private boolean hasGamePiece = false;

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();

        pad = new EasyGamepad(gamepad1);

        addComponents(
                new EasySubsystemComponent(lift, claw, flywheel),
                new EasyCommandComponent());

        EasyCommand sequence = EasyCommands.sequence(
                claw.close(),
                lift.up(),
                claw.open(),
                lift.down());

        EasyCommand parallel = EasyCommands.parallel(
                lift.up(),
                EasyCommands.sequence(EasyCommands.waitMs(300), claw.close()));

        EasyCommand race = EasyCommands.race(
                lift.up(),
                EasyCommands.waitMs(2000));

        EasyCommand deadline = EasyCommands.deadline(
                lift.up(),
                flywheel.shoot());

        EasyCommand conditional = EasyCommands.either(
                () -> hasGamePiece,
                claw.open(),
                claw.close());

        EasyCommand decorated = lift.up()
                .withTimeout(2500)
                .andThen(claw.open())
                .andThenRun(() -> telemetry.addLine("Delivered"))
                .afterDelay(200);

        EasyCommand timed = EasyCommands.runFor(800, () -> telemetry.addLine("Running for 800 ms"));
        EasyCommand held = EasyCommands.startEnd(
                () -> hasGamePiece = true,
                () -> hasGamePiece = false);

        EasyCommand routine = EasyRoutine.start()
                .run(() -> telemetry.addLine("Routine started"))
                .waitMs(500)
                .runFor(1000, () -> telemetry.addLine("Routine step"))
                .waitUntil(() -> lift.atTarget(), 3000)
                .build();

        pad.aButton().onPress(sequence);
        pad.bButton().onPress(parallel);
        pad.xButton().onPress(race);
        pad.yButton().onPress(deadline);
        pad.dpadUpButton().onPress(conditional);
        pad.dpadDownButton().onPress(decorated);
        pad.dpadLeftButton().onPress(routine);
        pad.dpadRightButton().whileHeld(held);
        pad.rightBumperButton().whileHeld(flywheel.shoot());
        pad.leftBumperButton().toggleOnPress(timed.repeatedly());
        pad.rightTriggerButton().onPress(lift.up());
        pad.leftTriggerButton().and(() -> pad.a()).debounce(100).onPress(lift.down());
    }

    @Override
    public void onUpdate() {
        pad.update();
        telemetry.addData("Lift at target", lift.atTarget());
        telemetry.addData("Flywheel at speed", flywheel.atSpeed());
    }
}
