package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import dev.nextftc.hardware.actuators.NextMotor;

import org.firstinspires.ftc.teamcode.subsystems.Robot;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

// Let Android Studio auto-import DummyPlugOpMode and Hub from BlazeFTC.
@TeleOp(name = "Shooter Blaze Test")
public class ShooterBlazeTest extends DummyPlugOpMode {
    // Start at 1 (~500 Hz target). Test 2 (~1 kHz target) in your second run. Don't go higher than 2.
    private static final int PACKETS_IN_FLIGHT = 1;

    // Set true to benchmark just the raw bulk-read callback before turning on Shooter.update().
    private static final boolean BENCHMARK_RAW_BULK_ONLY = false;

    private final AtomicBoolean desiredRunning = new AtomicBoolean(false);
    private final AtomicInteger pendingRpmSteps = new AtomicInteger(0);
    private volatile boolean stopping = false;

    // Callback-only timing accumulators.
    private long lastCallbackNanos = 0L;
    private long windowStartNanos = 0L;
    private long sumDtNanos = 0L;
    private long maxDtNanos = 0L;
    private int callbackCount = 0;

    // Snapshot published from the fast callback to the slow telemetry loop.
    private volatile double measuredHz = 0.0;
    private volatile double avgLoopMs = 0.0;
    private volatile double maxLoopMs = 0.0;
    private volatile double targetRpm = 0.0;
    private volatile double measuredRpm = 0.0;
    private volatile double appliedPower = 0.0;
    private volatile double supplyVoltage = 0.0;

    @Override
    public void runOpModeInBlaze() {
        NextMotor.Companion.getMotorEventLoop().clear();

        // 1. Initialize BlazeFTC (no telemetry arg) and swap hardwareMap motors
        //    BEFORE new Robot(hardwareMap) fetches them.
        initializeBlazeFTC();
        engageMotorAcceleration();

        Robot robot = null;
        try {
            robot = new Robot(hardwareMap);
            final Robot activeRobot = robot;

            telemetry.addLine("Ready. X: toggle shooter | D-pad Up/Down: RPM");
            telemetry.update();

            waitForStart();
            if (isStopRequested()) return;

            // 2. Replace Hub.ExHub with the Control Hub enum value (check autocomplete)
            //    if your shooter motor/encoder is plugged into the Control Hub.
            engageBulkReadAcceleration(Hub.ExHub, PACKETS_IN_FLIGHT, () -> {
                if (stopping) return null;

                long now = System.nanoTime();
                if (lastCallbackNanos != 0L) {
                    long dtNanos = now - lastCallbackNanos;
                    callbackCount++;
                    sumDtNanos += dtNanos;
                    if (dtNanos > maxDtNanos) {
                        maxDtNanos = dtNanos;
                    }
                    long windowNanos = now - windowStartNanos;
                    if (windowNanos >= 500_000_000L) {
                        measuredHz = (callbackCount * 1_000_000_000.0) / windowNanos;
                        avgLoopMs = (sumDtNanos / (double) callbackCount) / 1_000_000.0;
                        maxLoopMs = maxDtNanos / 1_000_000.0;

                        callbackCount = 0;
                        sumDtNanos = 0L;
                        maxDtNanos = 0L;
                        windowStartNanos = now;
                    }
                } else {
                    windowStartNanos = now;
                }
                lastCallbackNanos = now;

                if (!BENCHMARK_RAW_BULK_ONLY) {
                    int steps = pendingRpmSteps.getAndSet(0);
                    if (steps != 0) {
                        activeRobot.shooter.adjustTargetRpm(steps * Shooter.TARGET_STEP_RPM);
                    }

                    boolean shouldRun = desiredRunning.get();
                    if (shouldRun && !activeRobot.shooter.isRunning()) {
                        activeRobot.shooter.start();
                    } else if (!shouldRun && activeRobot.shooter.isRunning()) {
                        activeRobot.shooter.stop();
                    }

                    activeRobot.shooter.update();
                    // Flush NextMotor writes requested by shooter.update() on this same fast path.
                    NextMotor.Companion.getMotorEventLoop().poll();

                    targetRpm = activeRobot.shooter.getTargetRpm();
                    measuredRpm = activeRobot.shooter.getMeasuredRpm();
                    appliedPower = activeRobot.shooter.getAppliedPower();
                    supplyVoltage = activeRobot.shooter.getSupplyVoltage();
                }

                // Kotlin () -> Unit expects null (or kotlin.Unit.INSTANCE if the compiler complains).
                return null;
            });

            // 3. Start BlazeFTC native execution after registering callbacks.
            runBlazeFTC(0);

            // 4. Slow main loop: gamepads + display only (do NOT clearBulkCache() or poll NextMotor here).
            while (!isStopRequested()) {
                if (gamepad1.xWasPressed()) {
                    desiredRunning.set(!desiredRunning.get());
                }
                if (gamepad1.dpadUpWasPressed()) {
                    pendingRpmSteps.incrementAndGet();
                }
                if (gamepad1.dpadDownWasPressed()) {
                    pendingRpmSteps.decrementAndGet();
                }

                telemetry.addData("Mode", BENCHMARK_RAW_BULK_ONLY ? "RAW BULK ONLY" : "SHOOTER ACTIVE");
                telemetry.addData("Packets", PACKETS_IN_FLIGHT);
                telemetry.addData("Callback rate", "%.1f Hz", measuredHz);
                telemetry.addData("Avg / Max dt", "%.2f / %.2f ms", avgLoopMs, maxLoopMs);
                telemetry.addData("Shooter running", desiredRunning.get());
                telemetry.addData("Target / Measured RPM", "%.0f / %.0f", targetRpm, measuredRpm);
                telemetry.addData("Applied power", "%.2f", appliedPower);
                telemetry.addData("Voltage", "%.2f V", supplyVoltage);
                telemetry.update();

                sleep(50);
            }
        } finally {
            stopping = true;
            desiredRunning.set(false);
            try {
                if (robot != null) robot.close();
            } finally {
                NextMotor.Companion.getMotorEventLoop().poll();
                NextMotor.Companion.getMotorEventLoop().clear();
            }
            // DummyPlugOpMode's outer finally calls BlazeDummyPlug.closeBlazeFTC() automatically.
        }
    }
}