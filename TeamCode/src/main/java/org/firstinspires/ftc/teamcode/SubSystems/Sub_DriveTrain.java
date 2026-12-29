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
import com.skeletonarmy.marrow.weaver.PathConfig;
import com.skeletonarmy.marrow.weaver.Weaver;

import org.firstinspires.ftc.teamcode.pedro.Constants;

public class Sub_DriveTrain {
    final Follower follower;

    final Gamepad gamepad;

    final PoseFactory poseFactory = PoseFactory.degrees();
    Pose home = poseFactory.of(10, 10, 0);

    public Sub_DriveTrain(HardwareMap hardwareMap, Gamepad gamepad1) {
        this.gamepad = gamepad1;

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
        follower.setPose(home);
    }

    private DrivePowers getDrivePowers() {
        float forward = -gamepad.left_stick_y;
        float strafe = -gamepad.left_stick_x;
        float turn = -gamepad.right_stick_x;


        DrivePowers drivePowers;

        if (gamepad.right_trigger == 0) {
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

    public Follower getFollower() {
        return follower;
    }
}
