package org.firstinspires.ftc.teamcode.examples;

import dev.easyfamily.EasyStack.license.EasyLicense;

public final class ExampleConfig {

    public static final String LICENSE_KEY = "ES1-PASTE-YOUR-KEY-HERE";

    private ExampleConfig() {
    }

    public static void applyLicense() {
        EasyLicense.setKey(LICENSE_KEY);
    }
}
