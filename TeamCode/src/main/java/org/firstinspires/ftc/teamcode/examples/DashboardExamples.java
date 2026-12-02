package org.firstinspires.ftc.teamcode.examples;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import dev.easyfamily.EasyStack.dashboard.EasyDash;
import dev.easyfamily.EasyStack.dashboard.EasyTunable;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

@TeleOp(name = "Example Dashboard", group = "Examples")
public class DashboardExamples extends EasyOpMode {

    @EasyTunable
    public static double SPEED = 0.5;

    private double angle = 0;

    @Override
    public void initialize() {
        ExampleConfig.applyLicense();

        EasyDash.tunables(DashboardExamples.class);
        EasyDash.robotSize(18, 18);
        EasyDash.point("Basket", 12, 12);
        EasyDash.polyline("Route", new double[]{0, 0, 24, 0, 24, 24}, "#4d8dff");
        EasyDash.circle("Zone", 36, 36, 6, "#ffb86b");
        EasyDash.action("log-hello", "Say hello", () -> EasyDash.log("Hello from the dashboard"));
        EasyDash.log("Dashboard example ready");
    }

    @Override
    public void onUpdate() {
        angle += SPEED * 0.02;
        double x = 36 + 20 * Math.cos(angle);
        double y = 36 + 20 * Math.sin(angle);

        EasyDash.put("Angle", Math.toDegrees(angle) % 360);
        EasyDash.put("State", angle > Math.PI ? "second half" : "first half");
        EasyDash.pose(x, y, angle + Math.PI / 2);

        if (SPEED > 1.5) {
            EasyDash.warn("SPEED is high");
        }
    }
}
