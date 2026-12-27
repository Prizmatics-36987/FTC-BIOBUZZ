package org.firstinspires.ftc.teamcode.SubSystems;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.skeletonarmy.marrow.weaver.HeadingPolicy;
import com.skeletonarmy.marrow.weaver.PathConfig;
import com.skeletonarmy.marrow.weaver.PathResult;
import com.skeletonarmy.marrow.weaver.PedroPathingConverter;
import com.skeletonarmy.marrow.weaver.Weaver;
import com.skeletonarmy.marrow.zones.Point;
import com.skeletonarmy.marrow.zones.PolygonZone;

import org.firstinspires.ftc.teamcode.pedro.Constants;

public class Sub_DriveTrain {
    final Follower follower;

    final Gamepad gamepad1;

    final PoseFactory poseFactory = PoseFactory.degrees();
    final Pose defaultHome = poseFactory.of(10, 10, 0);

    public Sub_DriveTrain(HardwareMap hardwareMap, Gamepad gamepad1) {
        this.gamepad1 = gamepad1;

        Weaver.setConfig(new PathConfig()
                .intakeWidth(5)
                .robotWidth(16.5)
                .robotHeight(14)
        );

        follower = Constants.create(hardwareMap);
        setHome();
    }

    public void drive() {
        if (!follower.isBusy()) {
            DrivePowers drivePowers = getDrivePowers();
            follower.manual(drivePowers);
        }

        follower.update();
    }

    public void setHome() {
        follower.setPose(defaultHome);
    }

    private DrivePowers getDrivePowers() {
        float forward = -gamepad1.left_stick_y;
        float strafe = -gamepad1.left_stick_x;
        float turn = -gamepad1.right_stick_x;


        DrivePowers drivePowers;

        if (gamepad1.right_trigger == 0) {
            drivePowers = ManualDrive.fieldCentric(
                    forward,
                    strafe,
                    turn,
                    follower.pose().heading()
            );
        } else {
            drivePowers = new DrivePowers(
                    forward,
                    strafe,
                    turn
            );
        }

        return drivePowers;
    }

    public double getHeading() {
        return Math.toDegrees(follower.pose().heading());
    }

    public void snippetGoHome() {
        Pose currentPose = follower.pose();
        if (currentPose == defaultHome) {
            return;
        }
        Path toHome = Paths.line(currentPose, defaultHome).linear(currentPose, defaultHome);
//
//        PathResult toHome = Weaver.builder()
//                .start(PedroPathingConverter.toPoint(currentPose))
//                .addObstacle(new PolygonZone(new Point(70, 70),  25, 25))
////                .addObstacle(new PolygonZone(new Point(35, 35),  10, 10))
//                .addTarget(PedroPathingConverter.toPoint(defaultHome), HeadingPolicy.LOCKED)
//                .maxTargets(1)
//                .build();
//
//        follower.follow(PedroPathingConverter.toPath(toHome));
        follower.follow(toHome);
    }

    public void snippetShoot() {
        Pose shootPose1 = poseFactory.of(58, 20, 90);
        Pose shootPose2 = poseFactory.of(46, 22, 72);
        Pose shootPose3 = poseFactory.of(70, 22, 108);

        PathResult toShoot = Weaver.builder()
                .start(PedroPathingConverter.toPoint(follower.pose()))
//                .addObstacle(new PolygonZone(new Point(70, 70),  50, 50))
                .addObstacle(new PolygonZone(new Point(35, 35),  10, 10))
                .addTarget(PedroPathingConverter.toPoint(shootPose1), HeadingPolicy.LOCKED)
                .addTarget(PedroPathingConverter.toPoint(shootPose2), HeadingPolicy.LOCKED)
                .addTarget(PedroPathingConverter.toPoint(shootPose3), HeadingPolicy.LOCKED)
                .maxTargets(1)
                .build();

        follower.follow(PedroPathingConverter.toPath(toShoot));
    }

    public void snippetGoFlower(Pose currentPose, Pose flower1, Pose flower2, Pose flower3, Pose flower4) {
        Path toFlower = Paths.line(flower1, flower2);
        double flow1x = flower1.x(), flow1y = flower1.y();
        double flow2x = flower2.x(), flow2y = flower2.y();
        double flow3x = flower3.x(), flow3y = flower3.y();
        double flow4x = flower4.x(), flow4y = flower4.y();
        double curx = currentPose.x(), cury = currentPose.y();
        double line_to1 = Math.sqrt(Math.pow((curx - flow1x),2) + Math.pow((cury - flow1y),2));
        double line_to2 = Math.sqrt(Math.pow((curx - flow2x),2) + Math.pow((cury - flow2y),2));
        double line_to3 = Math.sqrt(Math.pow((curx - flow3x),2) + Math.pow((cury - flow3y),2));
        double line_to4 = Math.sqrt(Math.pow((curx - flow4x),2) + Math.pow((cury - flow4y),2));
        double fastest = Math.min(Math.min(line_to1, line_to2), Math.min(line_to3, line_to4));
        if (fastest == line_to1)
            toFlower = Paths.line(currentPose, flower1).linear(currentPose, flower1);
        else if (fastest == line_to2)
            toFlower = Paths.line(currentPose, flower2).linear(currentPose, flower2);
        else if (fastest == line_to3)
            toFlower = Paths.line(currentPose, flower3).linear(currentPose, flower3);
        else if (fastest == line_to4)
            toFlower = Paths.line(currentPose, flower4).linear(currentPose, flower4);
        follower.follow(toFlower);
    }

    public Follower getFollower() {
        return follower;
    }
}
