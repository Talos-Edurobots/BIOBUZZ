//package org.firstinspires.ftc.teamcode;
//
//// Βιβλιοθήκες Pedro Pathing για σημεία (Pose), διαδρομές (Path) και κίνηση (Follower)
//
//import static com.pedropathing.api.Paths.curve;
//import static com.pedropathing.api.Paths.line;
//
//import com.pedropathing.api.PoseFactory;
//import com.pedropathing.follower.Follower;
//import com.pedropathing.math.Pose;
//import com.pedropathing.paths.Path;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.util.ElapsedTime;
//
//import org.firstinspires.ftc.teamcode.subsystems.Robot;
//import org.firstinspires.ftc.teamcode.subsystems.Shooter;
//
//import dev.nextftc.hardware.actuators.NextMotor;
//
//// Βιβλιοθήκες FTC για OpMode και χρονόμετρο
//// Βιβλιοθήκη NextFTC για διαχείριση των μοτέρ
//// Τα δικά μας υποσυστήματα του ρομπότ (Drivetrain, Intake, Shooter, Turret, Gate κ.λπ.)
//// Συντόμευση για να γράφουμε line(...) αντί για Paths.line(...)
//
//
//// ΠΡΟΣΟΧΗ: Το @Disabled κρύβει το πρόγραμμα από το Driver Station!
//// Όταν φτιάξουμε το auto για να το δούμε και να το επιλέξουμε, σβήνουμε
////ή σχολιάστε (//) τη γραμμή @Disabled.
////@Disabled
//@Autonomous(name = "LasAuto", group = "Training")
//public final class LasAuto extends OpMode {
//    // =========================================================================
//    // 1. ΡΥΘΜΙΣΕΙΣ & ΣΗΜΕΙΑ ΠΙΣΤΑΣ (ΕΔΩ ΑΛΛΑΖΟΥΜΕ ΤΗ ΔΙΑΔΡΟΜΗ ΜΑΣ)
//    // =========================================================================
//
//    // Διακόπτης ασφαλείας:
//    // false = κινείται μόνο το drivetrain
//    // true  = δουλεύουν και όλοι οι μηχανισμοί (intake, shooter, gate κ.λπ.)
//    private static final boolean RUN_MECHANISMS = false; // Drive only on the first test.
//
//    // Διακόπτης Debugging βήμα-βήμα (μέχρι ποιο βήμα θα τρέξει το auto):
//    // 1 = τρέχει μόνο τη 1η διαδρομή (case 0) και σταματάει μόλις φτάσει στο pickupPose
//    // 2 = τρέχει διαδρομές 1 + 2 και σταματάει μόλις φτάσει στο scorePose
//    // 3 = τρέχει 1 + 2 + άνοιγμα/κλείσιμο gate και σταματάει πριν το park
//    // 4 = τρέχει ΟΛΟ το αυτόνομο μέχρι το parkPose
//    private static final int STOP_AT_STEP = 4;
//
//    // Φτιάχνουμε poses με γωνίες σε ΜΟΙΡΕΣ (degrees) αντί για ακτίνια (radians)
//    // Each pose is (x in inches, y in inches, heading in degrees).
//    private final PoseFactory poses = PoseFactory.degrees();
//
//    // κάθε pose είναι ένα σημείο στην πίστα (x, y, heading) — δηλαδή
//    // συντεταγμένες σε ίντσες και γωνία προσανατολισμού σε μοίρες.
//    // https://pedropathing.com/docs/fieldcoordinates-dark.png
//    // θα βρούμε τα Pose points απο το pedropathing visualiser
//    //https://visualizer.pedropathing.com/
//    // Ορίζουμε τα βασικά σημεία του αυτόνομου:
//    //poses.of(X σε ίντσες, Y σε ίντσες, Γωνία σε μοίρες)
//    private final Pose startPose = poses.of(56, 11, 180); // αφετηρία, shoot1
//    private final Pose pickupPose = poses.of(12, 12, 180); // corner pickup
//    private final Pose turnPose = poses.of(25, 15, 180); // turn curve
//    private final Pose cp1 = poses.of(22, 9.5, 0); // control point for curve
//    private final Pose acrossPose = poses.of(32, 97, 90); // moving across the field to other hive, shoot2
//    private final Pose acrossPose2 = poses.of(38, 110, 0); // finish moving
//    private final Pose startPickupPose = poses.of(38, 110, 90); //begins to intake from flower
//    private final Pose pickupFlower1Pose = poses.of(44, 115, 90); //pickup flower 1
//    private final Pose acrossPose3 = poses.of(17, 146, 136); // moves to second flower
//    private final Pose pickupFlower2Pose = poses.of(38, 19, 180);// pickup from Flower2
//    private final Pose endPose = poses.of(57, 131, 136);
//
//
//
//    // Δηλώνουμε τις διαδρομές που θα ενώσουν τα παραπάνω σημεία
//    private Path toPickup, toTurn, moveAcross, moveAcross2, flowerPickup1, flowerPickup2, flowerStart1, moveAcross3, toEnd;
//
//
//    // =========================================================================
//    // 2. ΑΝΤΙΚΕΙΜΕΝΑ ΡΟΜΠΟΤ & ΜΕΤΑΒΛΗΤΕΣ ΚΑΤΑΣΤΑΣΗΣ
//    // =========================================================================
//    private Robot robot; // Όλο το ρομπότ και οι μηχανισμοί του
//    private Follower follower; // Ο "οδηγός" του Pedro Pathing που ακολουθεί τα Paths
//    private int pathState; // Σε ποιο βήμα (case) της μηχανής καταστάσεων βρισκόμαστε
//    private final ElapsedTime gateTimer = new ElapsedTime(); // Χρονόμετρο (αντί για sleep!)
//
//    // =========================================================================
//    // 3. INIT - Τρέχει ΜΙΑ ΦΟΡΑ όταν πατάμε το κουμπί INIT στο Driver Station
//    // =========================================================================
//    @Override
//    public void init() {
//
//        // Καθαρίζουμε τυχόν παλιές εντολές μοτέρ από προηγούμενο run
//        NextMotor.Companion.getMotorEventLoop().clear();
//
//        // Αρχικοποιούμε το ρομπότ και παίρνουμε τον Pedro Pathing follower από το drivetrain
//        robot = new Robot(hardwareMap);
//        follower = robot.drivetrain.follower;
//
//        // Χτίζουμε όλες τις διαδρομές (Paths)
//        buildPaths();
//        // Λέμε στο Pedro Pathing σε ποιο σημείο της πίστας ξεκινάει το ρομπότ
//        follower.setPose(startPose);
//
//        // Ξεκινάμε από το βήμα 0 στο state machine
//        pathState = 0;
//    }
//
//    // Ενώνουμε τα σημεία (Poses) σε ευθείες διαδρομές (Paths)
//    private void buildPaths() {
//        toPickup = line(startPose, pickupPose).linear(startPose, pickupPose); //picks up corner pollen
//        toTurn = curve(pickupPose, cp1, turnPose).linear(pickupPose, turnPose); // first turn
//        moveAcross = line(turnPose, acrossPose).linear(turnPose, acrossPose); // moves across the field
//        moveAcross2 = line(acrossPose, acrossPose2).linear(acrossPose, acrossPose2); // finish moving across field, shoots
//        flowerStart1 = line(acrossPose2, startPickupPose).linear(acrossPose2, startPickupPose); // begins to intake from flower
//        flowerPickup1 = line(startPickupPose, pickupFlower1Pose).linear(startPickupPose, pickupFlower1Pose); // picks up from flower
//        moveAcross3 = line(pickupFlower1Pose, acrossPose3).linear(pickupFlower1Pose, acrossPose3); // moves across the field to flower2
//        flowerPickup2 = line(acrossPose3, pickupFlower2Pose).linear(acrossPose3, pickupFlower2Pose); // picks up from flower2
//        toEnd = line(pickupFlower2Pose, endPose).linear(pickupFlower2Pose, endPose); // shoots2
//
//    }
//
//    // =========================================================================
//    // 4. Η "ΚΑΡΔΙΑ" ΤΟΥ ΑΥΤΟΝΟΜΟΥ (Μηχανή Καταστάσεων / State Machine)
//    // Καλείται ξανά και ξανά μέσα από τη loop().
//    // =========================================================================
//    private void autonomousPathUpdate() {
//        switch (pathState) {
//            case 0: // ΒΗΜΑ 0: Άναψε το intake και ξεκίνα προς το σημείο συλλογής
//                if (RUN_MECHANISMS) {
//                    robot.gate.deactivate(); // Κλείσε την πύλη (gate)
//                    robot.flower.activate(); // Ενεργοποίησε τον μηχανισμό flower
//                    robot.intake.intake(1.0); // Βάλε το intake σε πλήρη ισχύ
//                    // robot.crWheel.setPower(-1.0); // Optional inward wheel, as in Main TeleOp.
//                }
//                follower.follow(toPickup); // Ξεκίνα τη διαδρομή toPickup
//                pathState = 1;  // Πήγαινε αμέσως στο βήμα 1
//                break;
//
//            case 1: // ΒΗΜΑ 1: Μόλις φτάσεις στο pickup, σταμάτα το intake, ετοίμασε shooter & πήγαινε στο score
//                // Το !follower.following() γίνεται true ΟΤΑΝ το ρομπότ ολοκληρώσει τη διαδρομή
//                if (!follower.following()) {
//                    if (STOP_AT_STEP <= 1) { requestOpModeStop(); break; } // Σταματάει εδώ αν STOP_AT_STEP == 1
//                    if (RUN_MECHANISMS) {
//                        robot.intake.stop();
//                        robot.flower.deactivate();
//                        // Ετοιμάζουμε τον πυργίσκο (turret) και τον εκτοξευτή (shooter) εν κινήσει!
//                        robot.turret.activate();
//                        robot.turret.setPosition(0.5);
//                        robot.shooter.setHoodPosition(0.5);
//                        robot.shooter.setTargetRpm(Shooter.DEFAULT_TARGET_RPM);
//                        robot.shooter.start();
//                    }
//                    follower.follow(toTurn); // Ξεκίνα τη διαδρομή toScore
//                    pathState = 2; // Πήγαινε στο βήμα 2
//                }
//                break; // προσοχή να μην ξεχνάμε τα break
//
//            case 2: // At score, wait for shooter speed before opening the gate.
//                // ΒΗΜΑ 2: Μόλις φτάσεις στο score ΚΑΙ ο shooter πιάσει στροφές, άνοιξε το gate
//                // Περιμένουμε: (1) να τελειώσει η διαδρομή ΚΑΙ (2) είτε να μην τρέχουν μηχανισμοί είτε ο shooter να είναι στις σωστές στροφές
//                if (!follower.following() && (!RUN_MECHANISMS || robot.shooter.isAtSpeed())) {
//                    if (STOP_AT_STEP <= 2) { requestOpModeStop(); break; } // Σταματάει εδώ αν STOP_AT_STEP == 2
//                    if (RUN_MECHANISMS) robot.gate.activate(); // Άνοιξε το gate για να εκτοξεύσει
//                    gateTimer.reset(); // Μηδένισε το χρονόμετρο για να μετρήσουμε 0.5 δευτερόλεπτα
//                    follower.follow(moveAcross); // Ξεκίνα τη διαδρομή toLeave
//                    pathState = 3; // Πήγαινε στο βήμα 3
//                }
//                break;
//
//            case 3: // Close the gate after half a second, then drive to park.
//                // ΒΗΜΑ 3: Μετά από 0.5 δευτερόλεπτο, κλείσε gate/shooter και πήγαινε για παρκάρισμα
//                if (!follower.following() && (!RUN_MECHANISMS || gateTimer.seconds() >= 0.5)) {
//                    if (RUN_MECHANISMS) {
//                        robot.gate.deactivate();
//                        robot.shooter.stop();
//                    }
//                    if (STOP_AT_STEP <= 3) { requestOpModeStop(); break; } // Σταματάει εδώ αν STOP_AT_STEP == 3
//                    follower.follow(moveAcross2);
//                    pathState = 4; // Πήγαινε στο βήμα 4
//                }
//                break;
//
//            case 4:
//                if(!follower.following()) {
//                    follower.follow(flowerStart1);
//                    pathState = 5;
//                }
//                break;
//            case 5:
//                if(!follower.following()) {
//                    follower.follow(flowerPickup1);
//                    pathState = 6;
//                }
//                break;
//            case 6:
//                if(!follower.following()) {
//                    follower.follow(moveAcross3);
//                    pathState = 7;
//                }
//                break;
//            case 7:
//                if(!follower.following()) {
//                    follower.follow(flowerPickup2);
//                    pathState = 8;
//                }
//                break;
//            case 8:
//                if(!follower.following()) {
//                    follower.follow(toEnd);
//                    pathState = 9;
//                }
//                break;
////            case 4: // Finish when the parking path ends.
//                // ΒΗΜΑ 4: Μόλις φτάσεις στο παρκάρισμα, τερμάτισε το αυτόνομο
// //               if (!follower.following()) requestOpModeStop();
// //               follower.follow(toEnd2); // Ξεκίνα τη διαδρομή toPark
////                pathState = 5;
// //               break;
//            case 9:
//                if (!follower.following()) {
//                    requestOpModeStop();
//                }
//                break;
//        }
//    }
//
//
//    // =========================================================================
//    // 5. LOOP - Τρέχει ΣΥΝΕΧΕΙΑ από τη στιγμή που πατάμε PLAY μέχρι το STOP
//    // (Αυτό το κομμάτι συνήθως ΔΕΝ χρειάζεται να το αλλάζουμε)
//    // =========================================================================
//    @Override
//    public void loop() {
//        // FTC calls loop() repeatedly. Pedro and the shooter both need updates to keep moving.
//        follower.update(); // Υπολογίζει και στέλνει κίνηση στους τροχούς
//        autonomousPathUpdate();  // Ελέγχει σε ποιο βήμα είμαστε
//        robot.shooter.update(); // Ενημερώνει τις στροφές του shooter (PID)
//        NextMotor.Companion.getMotorEventLoop().poll(); // Εκτελεί τις εντολές των μοτέρ
//
//        // Ενημέρωση LED (fos) και οθόνης του Driver Station (Telemetry) για debugging
//        if (RUN_MECHANISMS) robot.fos.showGateState(robot.gate.getState());
//        telemetry.addData("Step", pathState); // Δείχνει σε ποιο case είμαστε
//        telemetry.addData("Stop At", STOP_AT_STEP); // Δείχνει μέχρι ποιο βήμα θα τρέξει
//        telemetry.addData("Pose", follower.pose()); // Δείχνει πού νομίζει το ρομπότ ότι είναι
//        telemetry.update();
//    }
//
//    // =========================================================================
//    // 6. STOP - Τρέχει ΜΙΑ ΦΟΡΑ όταν τελειώσει το αυτόνομο ή πατηθεί STOP
//    // (Ασφαλής τερματισμός — συνήθως ΔΕΝ το αλλάζουμε)
//    // =========================================================================
//    @Override
//    public void stop() {
//        if (robot == null) return;
//        follower.stop();
//        follower.drivetrain.stop();
//        if (RUN_MECHANISMS && pathState > 0) {
//            robot.gate.deactivate();
//            robot.flower.deactivate();
//            robot.fos.showGateState(robot.gate.getState());
//        }
//        robot.close();
//        NextMotor.Companion.getMotorEventLoop().poll();
//        NextMotor.Companion.getMotorEventLoop().clear();
//    }
//}
