# EasyStack Starter

A ready-to-open FTC project with the FTC SDK and the EasyStack library already set up, plus a few small example OpModes. Download it, open it in Android Studio and start writing your robot code.

## What is inside

- `FtcRobotController`: the standard FTC SDK app module.
- `TeamCode`: where your code goes. It already depends on EasyStack and contains the `quickstart` examples.
- EasyStack `1.2.0`, added from Maven Central in `build.dependencies.gradle`:

```groovy
implementation 'io.github.ferreirovskizz:wintechlib:1.2.0'
```

## Getting started

1. Download this repository (green **Code** button, then **Download ZIP**) and unzip it, or clone it.
2. Open the folder in Android Studio and wait for Gradle to finish syncing. The first sync downloads the dependencies, so it needs internet.
3. In the Driver Station configuration, name your devices like this, or change the names in the code:

| Name | Device |
|---|---|
| `frontLeft`, `frontRight`, `backLeft`, `backRight` | drive motors |
| `lift` | lift motor |
| `flywheel` | flywheel motor |
| `claw` | servo |
| `imu` | Control Hub IMU |

4. Build and install the app on the Robot Controller (Control Hub or phone). The OpModes appear on the Driver Station in the group **Quickstart**.

## The examples

They live in `TeamCode/src/main/java/org/firstinspires/ftc/teamcode/quickstart`.

| File | What it shows |
|---|---|
| `QuickstartTeleOp.java` | `EasyOpMode`, `EasyMecanumDrive` field centric, `EasyRevIMU`, `EasyGamepad`, triggers, `EasyDash.put` |
| `QuickstartAuto.java` | `EasyCommands.sequence`, `runFor`, `waitMs`, subsystem commands |
| `Lift.java` | `EasyMotor` position control with limits and PID |
| `Claw.java` | `EasyServo` with limits and named states |
| `Flywheel.java` | `EasyMotor` velocity control and an `@EasyTunable` value |

TeleOp controls:

- Gamepad 1: sticks drive the robot, Start resets the heading.
- Gamepad 2: Y lift up, B lift down, A close claw, X open claw, right bumper (held) runs the flywheel.

The PID gains, the lift height (`HIGH`), the motor types and the IMU orientation are starting values. Tune them for your robot. When you are done with the examples, delete the `quickstart` folder and write your own code.

## EasyDash

EasyDash is the live dashboard that comes with EasyStack. With the robot running, connect your laptop to the robot network and open:

```
http://192.168.43.1:8090
```

You will see your motors, sensors, subsystems and commands without writing any telemetry code, and you can tune values live.

## License

The FTC SDK parts are covered by `FIRST-LICENSE`. EasyStack is published under the MIT license.
