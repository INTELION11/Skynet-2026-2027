package org.firstinspires.ftc.teamcode;
import static com.pedropathing.api.Paths.*;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.*;
import static com.pedropathing.ivy.pedro.PedroCommands.*;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import org.firstinspires.ftc.teamcode.pedro.Constants;   // your Pedro Pathing 3 Constants (change the package if yours is elsewhere)
/** Red alliance AUTO for Team 28818, drawn in the BIOBUZZ simulator with "Draw a path" (Pedro Pathing 3 + Ivy). */
@Autonomous(name = "Drawn Auto – Red", group = "BIOBUZZ")
public class DrawnAuto extends OpMode {
    private Follower follower;
    @Override public void init() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(drawn0);
        follower.update();
    }
    @Override public void start() {
        schedule(drawnPath());
    }
    @Override public void loop() {
        follower.update();
        Scheduler.execute();
        Pose p = follower.pose();
        telemetry.addData("Pose", "x %.1f  y %.1f  heading %.0f", p.x(), p.y(), Math.toDegrees(p.heading()));
        telemetry.update();
    }
    // >>> BIOBUZZ drawn path – made with "Draw a path" in the BIOBUZZ simulator. Draw it again there, or change it here.
    // Pedro coordinates in inches (0–144), headings in degrees. These are exact field spots for this alliance.
    private final PoseFactory drawnDeg = PoseFactory.degrees();
    private final Pose drawn0 = drawnDeg.of(61.0, 8.8, 90.0);   // start
    private final Pose drawn1 = drawnDeg.of(48.0, 31.5, 90.0);
    private final Pose drawn2 = drawnDeg.of(31.5, 51.5, 90.0);
    private final Pose drawn3 = drawnDeg.of(13.5, 85.5, 90.0);
    private final Pose drawn4 = drawnDeg.of(13.5, 107.0, 90.0);
    private final Pose drawn1c = drawnDeg.of(63.0, 33.0, 0);   // bends the line into drawn1
    private final Pose drawn2c = drawnDeg.of(35.5, 36.8, 0);   // bends the line into drawn2
    private final Pose drawn3c = drawnDeg.of(27.0, 64.0, 0);   // bends the line into drawn3

    /** The drawn path: each drive, then what the robot does at that point. */
    private Command drawnPath() {
        return sequential(
                follow(follower, path(curve(drawn0, drawn1c, drawn1).constant(drawn0),
                     curve(drawn1, drawn2c, drawn2).constant(drawn1),
                     curve(drawn2, drawn3c, drawn3).constant(drawn2),
                     line(drawn3, drawn4).tangent())));
    }
    // <<< BIOBUZZ drawn path
}
