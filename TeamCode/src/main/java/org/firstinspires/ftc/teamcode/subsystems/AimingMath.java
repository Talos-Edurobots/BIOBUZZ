package org.firstinspires.ftc.teamcode.subsystems;


import com.pedropathing.math.Pose;

public class AimingMath {

    // Hive target coordinates in the same field units as your Pedro Pathing Pose (typically inches)
    public static double HIVE_X = 72.0;
    public static double HIVE_Y = 144.0;

    public static double HIVE_BLUE_AUDIENCE_X = 70.75+11; // 84.0 14.17
    public static double HIVE_BLUE_AUDIENCE_Y = 70.75-20; // 60

    public static double HIVE_RED_AUDIENCE_X = 70.75-11; // 60
    public static double HIVE_RED_AUDIENCE_Y = 70.75-20; // 60

    public static double HIVE_BLUE_X = 70.75+11; // 84
    public static double HIVE_BLUE_Y = 70.75+20; // 84
    public static double HIVE_RED_X = 70.75-11; // 60
    public static double HIVE_RED_Y = 70.75+20; // 84


    // Turret pivot offset from the robot's center of rotation in robot-local frame (+X forward, +Y left)
    public static double TURRET_OFFSET_X = 0.0;
    public static double TURRET_OFFSET_Y = 0.0;

    /**
     * Calculates the robot-relative turret angle required to aim at a single hive.
     *
     * @param robotPose Current field Pose from Pedro Pathing (x, y, heading in radians CCW+)
     * @return Target turret angle in degrees in [-180, 180], where 0 is straight ahead,
     *         positive (+) is left (CCW), and negative (-) is right (CW).
     */
    public static double getTurretAngleDegrees(Pose robotPose, boolean isRed) {
        boolean isAtAudience = robotPose.y()<72;
        if (isRed && isAtAudience) {
            HIVE_X = HIVE_RED_AUDIENCE_X;
            HIVE_Y = HIVE_RED_AUDIENCE_Y;
        } else if (!isRed && isAtAudience) {
            HIVE_X = HIVE_BLUE_AUDIENCE_X;
            HIVE_Y = HIVE_BLUE_AUDIENCE_Y;
        } else if (isRed) {
            HIVE_X = HIVE_RED_X;
            HIVE_Y = HIVE_RED_Y;
        } else {
            HIVE_X = HIVE_BLUE_X;
            HIVE_Y = HIVE_BLUE_Y;
        }
        double heading = robotPose.heading();

        // Transform turret pivot offset from robot-local coordinates to field coordinates
        double turretX = robotPose.x()
                + (TURRET_OFFSET_X * Math.cos(heading) - TURRET_OFFSET_Y * Math.sin(heading));
        double turretY = robotPose.y()
                + (TURRET_OFFSET_X * Math.sin(heading) + TURRET_OFFSET_Y * Math.cos(heading));

        // Field angle from turret pivot to the hive
        double dx = HIVE_X - turretX;
        double dy = HIVE_Y - turretY;
        double fieldAngleRad = Math.atan2(dy, dx);

        // Convert to robot-relative angle and wrap cleanly into [-pi, pi]
        double relativeAngleRad = fieldAngleRad - heading;
        double wrappedAngleRad = Math.atan2(Math.sin(relativeAngleRad), Math.cos(relativeAngleRad));

        return Math.toDegrees(wrappedAngleRad);
    }
}
