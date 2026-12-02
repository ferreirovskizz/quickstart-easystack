# EasyStack Quickstart

A ready-to-open FTC project with the FTC SDK and the [EasyStack](https://easystack.duckdns.org/introduction) library already set up, plus one example OpMode for every area of the library. Download it, open it in Android Studio and start writing your robot code.

[Documentation](https://easystack.duckdns.org/introduction) | [Installation guide](https://easystack.duckdns.org/installation) | [EasyLicense (get your key)](https://easystack.duckdns.org/easylicense)

## What is inside

- `FtcRobotController`: the standard FTC SDK app module.
- `TeamCode`: where your code goes. It already depends on EasyStack and contains two groups of examples: `quickstart` (a small complete robot) and `examples` (one file per area).
- EasyStack `1.2.1`, added from Maven Central in `build.dependencies.gradle`:

```groovy
implementation 'io.github.ferreirovskizz:wintechlib:1.2.1'
```

## License key

From version 1.2.1 EasyStack needs a license key. Open `TeamCode/src/main/java/org/firstinspires/ftc/teamcode/examples/ExampleConfig.java` and replace `ES1-PASTE-YOUR-KEY-HERE` with your team's key. Every example calls `ExampleConfig.applyLicense()` first. In your own OpModes, call `EasyLicense.setKey("ES1-...")` at the start of `initialize()`.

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

## One example per area

These live in `TeamCode/src/main/java/org/firstinspires/ftc/teamcode/examples` and appear on the Driver Station in the group **Examples**. Each one only needs the devices it uses, so run the ones that match your robot.

| File | Classes shown |
|---|---|
| `UtilityExamples` | `EasyLowPassFilter`, `EasyMedianFilter`, `EasyMovingAverageFilter`, `EasySimpleKalmanFilter`, `EasySlewRateLimiter`, `EasyDebouncer`, `EasyEdgeDetector`, `EasyInterpLUT`, `EasyLoopTimer`, `EasyMathFunctions` |
| `SensorExamples` | `EasyRevIMU`, `EasyRevDistanceSensor`, `EasyRevColorSensor`, `EasyDigitalDevice` |
| `ServoExamples` | `EasyServo`, `EasyServoGroup`, `EasyCRServo` |
| `MotorExamples` | `EasyMotor`, `EasyMotorGroup`, `EasyMotorType` |
| `ControlExamples` | `EasyPIDController`, `EasyPIDFController`, `EasyBangBangController`, `EasySquIDFController`, `EasyProfiledPID`, `EasyArmFeedforward`, `EasyElevatorFeedforward`, `EasySimpleMotorFeedforward`, `EasyFFController` |
| `TankDriveExample` | `EasyDifferentialDrive` with arcade and tank control |
| `KiwiDriveExample` | `EasyHolonomicDrive` field centric |
| `SwerveDriveExample` | `EasySwerveDrivetrain`, `EasySwerveModule`, `EasyChassisSpeed`, `EasyAbsoluteAnalogEncoder`, positional `EasyCRServo`, X lock |
| `VisionExamples` | `EasyCamera` (webcam ball detection and auto aim) |
| `LimelightExample` | `EasyLimelight` (ball detection, AprilTags, latency) |
| `StateSubsystemExample` | `EasyStateSubsystem` (the `IntakeStateMachine` enum state machine) |
| `MotionProfileExample` | `EasyTrapezoidProfile`, `EasyTrapezoidProfileCommand` |
| `SplineExample` | `EasyQuinticHermiteSpline`, `EasySplineParameterizer` |
| `AdvancedCommandExamples` | `EasyMecanumDriveCommand`, `EasyAxisCommand`, `EasyRampCommand`, `EasyPulseCommand`, `EasySelectCommand`, `EasyWaitUntilStableCommand`, `EasyTelemetryCommand` |
| `CommandExamples` | `EasyCommands` (sequence, parallel, race, deadline, either, runFor, startEnd), `EasyRoutine`, command decorators, `EasyTrigger` |
| `GeometryAndTrajectoryExamples` | `EasyPose2d`, `EasyRotation2d`, `EasyTranslation2d`, `EasyVector2d`, `EasyTrajectoryGenerator`, `EasyTrajectoryConfig`, constraints |
| `DashboardExamples` | `EasyDash` values, pose, shapes, actions, `@EasyTunable` |

The mecanum drivetrain, subsystems and `EasyGamepad` are shown in the `quickstart` examples above.

## EasyDash

EasyDash is the live dashboard that comes with EasyStack. With the robot running, connect your laptop to the robot network and open:

```
http://192.168.43.1:8090
```

You will see your motors, sensors, subsystems and commands without writing any telemetry code, and you can tune values live.

## Teams

EasyStack is built by three FIRST teams working together:

| Team | Number |
|---|---|
| Robotech | FTC 26914 |
| SpaceTech | FTC 23504 |
| WinT | 3794 |

Questions, ideas or something missing? Reach out through the contacts on the [documentation site](https://easystack.duckdns.org/introduction).

## License

The FTC SDK parts are covered by `FIRST-LICENSE`. EasyStack is distributed through Maven Central and requires a license key.
