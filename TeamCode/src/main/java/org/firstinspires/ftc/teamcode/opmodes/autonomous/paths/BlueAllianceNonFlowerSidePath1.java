package org.firstinspires.ftc.teamcode.opmodes.autonomous.paths;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.commands.Commands.waitUntil;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.robot.Robot;

public class BlueAllianceNonFlowerSidePath1 {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 8, 90);
    private final Pose path1 = poseFactory.of(56.3394, 41.8838, 90);
    private final Pose point2Start = poseFactory.of(56.3394, 41.8838, 90);
    private final Pose point2 = poseFactory.of(14.8203, 46.3181, 180);
    public static double shotsWaitTime = 4000; //ms

    private HardwareMap hw = null;
    private Robot robot = null;
    private Telemetry telemetry = null;
    public BlueAllianceNonFlowerSidePath1(HardwareMap hw, Robot robot, Telemetry telemetry){
        this.hw = hw;
        this.robot = robot;
        this.telemetry = telemetry;

        robot.drivetrain.setPose(start);
        robot.drivetrain.update();

        schedule(autoRoutine());
    }

    private Command autoRoutine() {

        return sequential(

                robot.drivetrain.followPath(path1()),
                waitUntil(robot.launcher::atTargetVelocity).then(robot.feeder.on()),

                waitMs(shotsWaitTime), //wait until all 4 shots fired
                robot.launcher.off(),
                robot.feeder.off(),
                robot.pusher.pusherDown(),

                robot.drivetrain.followPath(path2())

        );
    }

    private Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    private Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);}

}
