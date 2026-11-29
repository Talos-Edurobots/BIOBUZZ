# Graph Report - BIOBUZZ  (2026-11-21)

## Corpus Check
- 114 files · ~113,786 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 19 file(s) not represented in the graph (top: .xml 11, (none) 2, .jar 2)

## Summary
- 1477 nodes · 3144 edges · 106 communities (56 shown, 50 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 103 edges (avg confidence: 0.86)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `b33fa8f9`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- list
- Override
- com.qualcomm.robotcore.eventloop.opmode.Disabled
- SensorBNO055IMU.java
- MainTeleOp.java
- FtcRobotControllerActivity
- Release Information
- UtilityTestHardware.java
- Shooter
- com.qualcomm.robotcore.util.ElapsedTime
- com.qualcomm.robotcore.hardware.IMU
- com.pedropathing.tuning.autotune.TuningOpMode
- TwoWheelTuner.java
- ThreeWheelTuner.java
- OctoQuadTuner.java
- SensorColor.java
- com.pedropathing.localization.Localizer
- ThreeWheelIMUTuner.java
- Override
- distanceunit
- PodType
- com.qualcomm.robotcore.eventloop.opmode.OpMode
- MechanismControls
- MecanumTuner.java
- Constants.java
- CRWheel
- .run
- SampleRevBlinkinLedDriver
- dev.nextftc.hardware.actuators.NextServo
- OTOSTuner.java
- Gate
- .requestRobotRestart
- SensorKLNavxMicro.java
- Intake
- Flower
- PermissionValidatorWrapper.java
- Tests
- .onServiceBind
- Fos
- SensorGoBildaPinpoint
- Debugger.java
- RobotHardware
- DataTransportSetup
- README.md
- RobotAutoDriveByGyro_Linear
- SensorLimelight3A.java
- How can I contribute?
- .onSharedPreferenceChanged
- Sample Class/Opmode conventions
- HeadingBraking
- BasicOpMode_Iterative
- ConceptNullOp
- ConceptVisionColorLocator_Circle
- RobotTeleopTank_Iterative
- .runOpMode
- SensorSparkFunOTOS.java
- com.qualcomm.robotcore.eventloop.opmode.OpModeRegister
- SensorOctoQuadLocalization
- ConceptExploringIMUOrientation
- ConceptGamepadRumble
- .runOpMode
- .runOpMode
- Version 5.5 (20200824-090813)
- Version 6.0 (20200921-085816)
- State
- HeadingTuner
- State
- StrafeTranslational
- Test
- teamcode/readme.md
- .runOpMode
- Version 12.0 (20260907-090034)
- Version 11.2 (20260707-102819)
- Version 10.1.1 (20241102-092223)
- Version 10.0  (20240828-111152)
- Version 9.0 (20230830-154348)
- Version 8.2 (20230707-131020)
- Version 7.2 (20220723-130006)
- Version 9.2 (20240701-085519)
- Template
- Caution
- Motor kV test from the laptop
- Version 8.1 (20221121-115119)
- Version 8.0 (20220907-131644)
- Version 11.1 (20251231-104637)
- Version 10.2 (20250121-174034)
- Version 10.1 (20240919-122750)
- Version 9.0.1 (20230929-083754)
- Version 6.2 (20210218-074821)
- Version 11.2.1 (20260724-093406)
- SHOOTER_CONTROL.md
- Tuning.java

## God Nodes (most connected - your core abstractions)
1. `FtcRobotControllerActivity` - 62 edges
2. `Release Information` - 61 edges
3. `Shooter` - 39 edges
4. `MechanismControls` - 27 edges
5. `ShooterTest` - 18 edges
6. `UtilityTestHardware` - 17 edges
7. `Gate` - 17 edges
8. `ForwardBraking` - 16 edges
9. `StrafeBraking` - 16 edges
10. `Intake` - 16 edges

## Surprising Connections (you probably didn't know these)
- `Enhancements` --references--> `ConceptVisionColorSensor`  [INFERRED]
  README.md → FtcRobotController/src/main/java/org/firstinspires/ftc/robotcontroller/external/samples/ConceptVisionColorSensor.java
- `Enhancements` --references--> `ConceptGamepadEdgeDetection`  [INFERRED]
  README.md → FtcRobotController/src/main/java/org/firstinspires/ftc/robotcontroller/external/samples/ConceptGamepadEdgeDetection.java
- `Version 5.4 (20200108-101156)` --references--> `ConceptMotorBulkRead`  [INFERRED]
  README.md → FtcRobotController/src/main/java/org/firstinspires/ftc/robotcontroller/external/samples/ConceptMotorBulkRead.java
- `Enhancements` --references--> `ConceptVisionColorLocator_Circle`  [INFERRED]
  README.md → FtcRobotController/src/main/java/org/firstinspires/ftc/robotcontroller/external/samples/ConceptVisionColorLocator_Circle.java
- `Enhancements` --references--> `ConceptVisionColorLocator_Rectangle`  [INFERRED]
  README.md → FtcRobotController/src/main/java/org/firstinspires/ftc/robotcontroller/external/samples/ConceptVisionColorLocator_Rectangle.java

## Import Cycles
- None detected.

## Communities (106 total, 50 thin omitted)

### Community 0 - "list"
Cohesion: 0.05
Nodes (8): ConceptAprilTag, ConceptAprilTagEasy, ConceptAprilTagLocalization, ConceptAprilTagMultiPortal, ConceptAprilTagOptimizeExposure, ConceptAprilTagSwitchableCameras, RobotAutoDriveToAprilTagOmni, RobotAutoDriveToAprilTagTank

### Community 1 - "Override"
Cohesion: 0.05
Nodes (15): OctoSwerveDrive, OctoSwerveModule, TelemetryMenu.OptionElement, TelemetryMenu.OptionElement, TelemetryMenu.StaticClickableOption, TelemetryMenu, BooleanOption, Element (+7 more)

### Community 2 - "com.qualcomm.robotcore.eventloop.opmode.Disabled"
Cohesion: 0.06
Nodes (17): ConceptGamepadEdgeDetection, ConceptGamepadTouchpad, ConceptRampMotorSpeed, ConceptScanServo, ConceptSoundsASJava, ConceptSoundsOnBotJava, ConceptSoundsSKYSTONE, ConceptTelemetry (+9 more)

### Community 4 - "SensorBNO055IMU.java"
Cohesion: 0.06
Nodes (16): SensorBNO055IMU, Func<String>, Func<String>, Func<String>, Func<String>, Func<String>, Func<String>, Func<String> (+8 more)

### Community 5 - "MainTeleOp.java"
Cohesion: 0.06
Nodes (10): Bug Fixes, Bug fixes, Enhancements, Enhancements and New Features, Version 7.0 (20210915-141025), Version 9.1 (20240215-115542), MainTeleOp, Drivetrain (+2 more)

### Community 6 - "FtcRobotControllerActivity"
Cohesion: 0.07
Nodes (3): FtcRobotControllerActivity, ActionBar.OnMenuVisibilityListener, RobotRestarter

### Community 7 - "Release Information"
Cohesion: 0.05
Nodes (39): Local ftclogger development, Release 15.08.03.001, Release 15.10.06.002, Release 15.11.04.001, Release 16.01.04, Release 16.02.09, Release 16.03.09, Release 16.03.30 (+31 more)

### Community 8 - "UtilityTestHardware.java"
Cohesion: 0.10
Nodes (3): UtilityTestGamepad, UtilityTestHardware, Device

### Community 10 - "com.qualcomm.robotcore.util.ElapsedTime"
Cohesion: 0.11
Nodes (6): BasicOmniOpMode_Linear, BasicOpMode_Linear, ConceptRevSPARKMini, RobotAutoDriveByEncoder_Linear, RobotAutoDriveByTime_Linear, RobotTeleopPOV_Linear

### Community 11 - "com.qualcomm.robotcore.hardware.IMU"
Cohesion: 0.13
Nodes (5): SensorAndyMarkIMUNonOrthogonal, SensorAndyMarkIMUOrthogonal, SensorIMUNonOrthogonal, SensorIMUOrthogonal, Enhancements

### Community 12 - "com.pedropathing.tuning.autotune.TuningOpMode"
Cohesion: 0.15
Nodes (8): TestsCurve, TestsDriving, TestsHold, TestsInterpolation, TestsLine, TestsLocalization, TestsOdometry, TestsPose

### Community 13 - "TwoWheelTuner.java"
Cohesion: 0.14
Nodes (7): TwoWheelForwardDirection, TwoWheelForwardResolution, TwoWheelOffsets, TwoWheelSetup, TwoWheelStrafeDirection, TwoWheelStrafeResolution, TwoWheelTuner

### Community 14 - "ThreeWheelTuner.java"
Cohesion: 0.13
Nodes (6): ConceptMotorBulkRead, Version 5.4 (20200108-101156), ThreeWheelOffsets, ThreeWheelResolution, ThreeWheelTuner, ThreeWheelTurn

### Community 15 - "OctoQuadTuner.java"
Cohesion: 0.12
Nodes (10): OctoQuadCustomPodScalar, OctoQuadForwardDirection, OctoQuadHeadingScalar, OctoQuadOffsets, OctoQuadStrafeDirection, OctoQuadTuner, PodType, CUSTOM (+2 more)

### Community 16 - "SensorColor.java"
Cohesion: 0.12
Nodes (4): ConceptLEDStick, RobotAutoDriveToLine_Linear, SensorColor, SensorMRColor

### Community 17 - "com.pedropathing.localization.Localizer"
Cohesion: 0.25
Nodes (4): ForesightTuner, ForwardBraking, ForwardVelocity, StrafeBraking

### Community 18 - "ThreeWheelIMUTuner.java"
Cohesion: 0.17
Nodes (4): ThreeWheelIMUOffsets, ThreeWheelIMUResolution, ThreeWheelIMUTuner, ThreeWheelIMUTurn

### Community 19 - "Override"
Cohesion: 0.13
Nodes (3): View.OnClickListener, PopupMenu.OnMenuItemClickListener, View.OnTouchListener

### Community 20 - "distanceunit"
Cohesion: 0.13
Nodes (3): SensorAndyMarkTOF, SensorMRRangeSensor, SensorREV2mDistance

### Community 21 - "PodType"
Cohesion: 0.16
Nodes (8): PinpointCustomPodScalar, PinpointForwardDirection, PinpointOffsets, PinpointStrafeDirection, PodType, CUSTOM, FOUR_BAR, SWING_ARM

### Community 22 - "com.qualcomm.robotcore.eventloop.opmode.OpMode"
Cohesion: 0.16
Nodes (3): ConceptBlackboard, ConceptRevLED, RobotTeleopMecanumFieldRelativeDrive

### Community 24 - "MecanumTuner.java"
Cohesion: 0.14
Nodes (5): Direction, FORWARD, REVERSE, MecanumTuner, SpinMotor

### Community 27 - ".run"
Cohesion: 0.16
Nodes (4): ForwardDeceleration, ForwardTranslational, StrafeDeceleration, StrafeVelocity

### Community 29 - "SampleRevBlinkinLedDriver"
Cohesion: 0.20
Nodes (4): SampleRevBlinkinLedDriver, DisplayKind, AUTO, MANUAL

### Community 30 - "dev.nextftc.hardware.actuators.NextServo"
Cohesion: 0.17
Nodes (3): ControlMode, OPEN_LOOP, VELOCITY

### Community 31 - "OTOSTuner.java"
Cohesion: 0.17
Nodes (4): OTOSAngularScalar, OTOSLinearScalar, OTOSOffsets, OTOSTuner

### Community 32 - "Gate"
Cohesion: 0.26
Nodes (4): Gate, State, CLOSED, OPEN

### Community 37 - "Flower"
Cohesion: 0.23
Nodes (4): Flower, State, ACTIVE, INACTIVE

### Community 39 - "Tests"
Cohesion: 0.18
Nodes (10): Tests, Test, CURVED, DRIVING, HOLD, INTERPOLATION_CURVED, LINE, LOCALIZATION (+2 more)

### Community 42 - "SensorGoBildaPinpoint"
Cohesion: 0.22
Nodes (6): SensorGoBildaPinpoint, Breaking Changes, Bug Fixes, Enhancements, Known Issues, Version 10.3 (20250625-090416)

### Community 46 - "README.md"
Cohesion: 0.18
Nodes (10): Downloading the Project, Getting Help, Getting Started, Javadoc Reference Material, NOTICE, Online User Forum, Requirements, Sample OpModes (+2 more)

### Community 50 - "How can I contribute?"
Cohesion: 0.22
Nodes (8): Before submitting a bug report, Contributing to the FTC SDK, Guidlines for experienced GIT users., How can I contribute?, How Do I Submit A (Good) Bug Report?, Pull requests, Report bugs, Suggesting Enhancements

### Community 52 - "Sample Class/Opmode conventions"
Cohesion: 0.25
Nodes (7): Device Configuration Names, Device Object Names, OpMode code Comments, OpMode Name, Sample Class/Opmode conventions, Sample OpMode Content/Style, V 1.1.0  8/9/2017

### Community 53 - "HeadingBraking"
Cohesion: 0.29
Nodes (5): HeadingBraking, State, BRAKE, DONE, DRIVE

### Community 56 - "ConceptVisionColorLocator_Circle"
Cohesion: 0.29
Nodes (3): ConceptVisionColorLocator_Circle, ConceptVisionColorLocator_Rectangle, Enhancements

### Community 67 - "Version 5.5 (20200824-090813)"
Cohesion: 0.40
Nodes (5): Breaking changes, Bug fixes, Enhancements, New features, Version 5.5 (20200824-090813)

### Community 68 - "Version 6.0 (20200921-085816)"
Cohesion: 0.40
Nodes (5): Bug fixes, Enhancements, Important Notes, New features, Version 6.0 (20200921-085816)

### Community 69 - "State"
Cohesion: 0.40
Nodes (5): State, BRAKE, DONE, DRIVE, WAIT

### Community 71 - "State"
Cohesion: 0.40
Nodes (5): State, BRAKE, DONE, DRIVE, WAIT

### Community 73 - "Test"
Cohesion: 0.40
Nodes (5): Test, FORWARD, IDLE, LEFT, TURN

### Community 74 - "teamcode/readme.md"
Cohesion: 0.40
Nodes (4): ADVANCED Multi-Team App management:  Cloning the TeamCode Module, Creating your own OpModes, Naming of Samples, TeamCode Module

### Community 76 - "Version 12.0 (20260907-090034)"
Cohesion: 0.50
Nodes (4): Breaking Changes, Bug Fixes, Enhancements, Version 12.0 (20260907-090034)

### Community 77 - "Version 11.2 (20260707-102819)"
Cohesion: 0.50
Nodes (4): Breaking Changes, Bug Fixes, Enhancements, Version 11.2 (20260707-102819)

### Community 78 - "Version 10.1.1 (20241102-092223)"
Cohesion: 0.50
Nodes (4): Breaking Changes, Enhancements, Known Issues, Version 10.1.1 (20241102-092223)

### Community 79 - "Version 10.0  (20240828-111152)"
Cohesion: 0.50
Nodes (4): Breaking Changes, Bug Fixes, Enhancements, Version 10.0  (20240828-111152)

### Community 80 - "Version 9.0 (20230830-154348)"
Cohesion: 0.50
Nodes (4): Breaking Changes, Bug Fixes, Enhancements, Version 9.0 (20230830-154348)

### Community 81 - "Version 8.2 (20230707-131020)"
Cohesion: 0.50
Nodes (4): Breaking Changes, Bug Fixes, New features, Version 8.2 (20230707-131020)

### Community 82 - "Version 7.2 (20220723-130006)"
Cohesion: 0.50
Nodes (4): Breaking Changes, Bug fixes, Enhancements, Version 7.2 (20220723-130006)

### Community 83 - "Version 9.2 (20240701-085519)"
Cohesion: 0.50
Nodes (4): Bug Fixes, Enhancements, Important Notes, Version 9.2 (20240701-085519)

### Community 87 - "Version 8.1 (20221121-115119)"
Cohesion: 0.67
Nodes (3): Breaking Changes, Bug Fixes, Version 8.1 (20221121-115119)

### Community 88 - "Version 8.0 (20220907-131644)"
Cohesion: 0.67
Nodes (3): Breaking Changes, Enhancements, Version 8.0 (20220907-131644)

### Community 89 - "Version 11.1 (20251231-104637)"
Cohesion: 0.67
Nodes (3): Bug Fixes, Enhancements, Version 11.1 (20251231-104637)

### Community 90 - "Version 10.2 (20250121-174034)"
Cohesion: 0.67
Nodes (3): Bug Fixes, Enhancements, Version 10.2 (20250121-174034)

### Community 91 - "Version 10.1 (20240919-122750)"
Cohesion: 0.67
Nodes (3): Bug Fixes, Enhancements, Version 10.1 (20240919-122750)

### Community 92 - "Version 9.0.1 (20230929-083754)"
Cohesion: 0.67
Nodes (3): Bug Fixes, Enhancements, Version 9.0.1 (20230929-083754)

### Community 93 - "Version 6.2 (20210218-074821)"
Cohesion: 0.67
Nodes (3): Bug fixes, Enhancements, Version 6.2 (20210218-074821)

## Knowledge Gaps
- **39 isolated node(s):** `MANUAL`, `AUTO`, `DRIVE`, `BRAKE`, `DONE` (+34 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 408 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **50 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Release Information` connect `Release Information` to `MainTeleOp.java`, `ThreeWheelTuner.java`, `SensorGoBildaPinpoint`, `README.md`, `Version 5.5 (20200824-090813)`, `Version 6.0 (20200921-085816)`, `Version 12.0 (20260907-090034)`, `Version 11.2 (20260707-102819)`, `Version 10.1.1 (20241102-092223)`, `Version 10.0  (20240828-111152)`, `Version 9.0 (20230830-154348)`, `Version 8.2 (20230707-131020)`, `Version 7.2 (20220723-130006)`, `Version 9.2 (20240701-085519)`, `Version 8.1 (20221121-115119)`, `Version 8.0 (20220907-131644)`, `Version 11.1 (20251231-104637)`, `Version 10.2 (20250121-174034)`, `Version 10.1 (20240919-122750)`, `Version 9.0.1 (20230929-083754)`, `Version 6.2 (20210218-074821)`, `Version 11.2.1 (20260724-093406)`?**
  _High betweenness centrality (0.129) - this node is a cross-community bridge._
- **What connects `MANUAL`, `AUTO`, `DRIVE` to the rest of the system?**
  _39 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `list` be split into smaller, more focused modules?**
  _Cohesion score 0.05420054200542006 - nodes in this community are weakly interconnected._
- **Why does `ConceptMotorBulkRead` connect `ThreeWheelTuner.java` to `com.qualcomm.robotcore.eventloop.opmode.Disabled`?**
  _High betweenness centrality (0.113) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.05213089802130898 - nodes in this community are weakly interconnected._
- **Why does `Version 5.4 (20200108-101156)` connect `ThreeWheelTuner.java` to `Release Information`?**
  _High betweenness centrality (0.099) - this node is a cross-community bridge._
- **Should `com.qualcomm.robotcore.eventloop.opmode.Disabled` be split into smaller, more focused modules?**
  _Cohesion score 0.06436487638533675 - nodes in this community are weakly interconnected._