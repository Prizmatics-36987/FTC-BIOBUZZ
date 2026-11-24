package org.firstinspires.ftc.teamcode.SubSystems;

import com.pedropathing.api.Paths;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public class Sub_DriveTrain {
    final Follower follower;

    final Gamepad gamepad1;


    public Sub_DriveTrain(HardwareMap hardwareMap, Gamepad gamepad1) {
        this.gamepad1 = gamepad1;

        follower = Constants.create(hardwareMap);
        follower.setPose(Pose.zero());
    }

    public void drive() {
        if (!follower.isBusy()) {
            DrivePowers drivePowers = getDrivePowers();
            follower.manual(drivePowers);
        }

        follower.update();
    }

    public void setHome() {
        follower.setPose(Pose.zero());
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

    public void snippetGoHome() {
        Pose currentPose = follower.pose();
        Path toHome = Paths.line(currentPose, Pose.zero()).linear(currentPose, Pose.zero());
        follower.follow(toHome);
    }
    public void goFlower(Pose currentPose, Pose flower1, Pose flower2, Pose flower3, Pose flower4) {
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
}
