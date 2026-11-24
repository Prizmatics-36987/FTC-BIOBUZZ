package org.firstinspires.ftc.teamcode.OpMode.TeleOp;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.config.Modifier;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.PathSegment;
import com.pedropathing.paths.interpolator.Interpolator;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.SubSystems.Sub_DriveTrain;
import org.firstinspires.ftc.teamcode.SubSystems.Sub_Intake;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.Collections;
import java.util.List;

@TeleOp(name="M_Flower", group="Linear OpMode")
public class M_Flower extends OpMode {
    Follower follower;

    Sub_DriveTrain driveTrain;

    //?
    Sub_Intake intake;
    final double INTAKE_POWER = 0.75;

    boolean intake_active = false;

    //?

    PoseFactory poseFactory = PoseFactory.degrees();
    Pose flower1 = poseFactory.of(10, 10, 180);
    Pose flower2 = poseFactory.of(10, 50, 180);
    Pose flower3 = poseFactory.of(50, 10, 180);
    Pose flower4 = poseFactory.of(50, 50, 180);
    Pose currentPose;

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        driveTrain = new Sub_DriveTrain(hardwareMap, gamepad1);
        //?
        intake = new Sub_Intake(hardwareMap);
    }
    @Override
    public void loop() {
        follower.update();
        currentPose = follower.pose();

        driveTrain.drive();


        telemetry.addData("general current", currentPose);
        telemetry.update();


        if (gamepad1.touchpadWasPressed()) {
            driveTrain.snippetGoHome();
        }

        if (gamepad1.leftTriggerWasPressed() && !follower.isBusy()) {
            driveTrain.goFlower(currentPose, flower1, flower2, flower3, flower4);
            //?
            if (!follower.isBusy()){
                intake_active = !intake_active;
            }
        }
        intake.setPower(intake_active ? INTAKE_POWER : 0);
    }
}
