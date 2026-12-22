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
        Path toHome = Paths.line(currentPose, defaultHome).linear(currentPose, defaultHome);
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

    public Follower getFollower() {
        return follower;
    }
}
