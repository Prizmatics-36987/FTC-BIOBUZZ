package org.firstinspires.ftc.teamcode.OpMode.Utillities;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.SubSystems.Sub_Turret;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Config
@Autonomous(name="A_LockTurret", group = "Linear OpMode")
public class A_LockTurret extends OpMode {
    private Sub_Turret turret;
    public static int target;
    private static Follower follower;
    private PoseFactory poseFactory = PoseFactory.degrees();
    private Pose startPose = poseFactory.of(10, 10, 90);
    private Pose hivePose = poseFactory.of(33, 35, 90);

    @Override
    public void init() {
        turret = new Sub_Turret(hardwareMap);
        follower = Constants.create(hardwareMap);

        follower.setPose(startPose);
    }

    @Override
    public void loop() {
        Pose pose = follower.pose();
        double test = Math.toDegrees(Math.atan2(hivePose.y() - pose.y(), hivePose.x() - pose.x()));
        turret.moveToTarget(test);
        telemetry.addLine(String.valueOf(test));

        telemetry.update();
        follower.update();
    }
}
