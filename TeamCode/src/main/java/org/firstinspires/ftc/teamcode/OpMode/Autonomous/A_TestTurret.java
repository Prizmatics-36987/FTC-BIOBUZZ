package org.firstinspires.ftc.teamcode.OpMode.Autonomous;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.SubSystems.Sub_DriveTrain;
import org.firstinspires.ftc.teamcode.SubSystems.Sub_Outtake;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Config
@Autonomous(name="A_TestTurret", group="Linear OpMode")
public class A_TestTurret extends OpMode {
    Sub_DriveTrain driveTrain;
    Sub_Outtake outtake;

    public static int TARGET = 100;
    private Follower follower;

    @Override
    public void init() {
        driveTrain = new Sub_DriveTrain(hardwareMap, gamepad1);
        outtake = new Sub_Outtake(hardwareMap);

        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        follower = Constants.create(hardwareMap);
    }

    @Override
    public void loop() {
//        outtake.setProportional(P);
//        outtake.setIntegral(I);
//        outtake.setDerivative(D);

        outtake.moveTurretToPosition(TARGET);

        telemetry.addData("pos: ", outtake.getTurretPositionInDegrees());
        telemetry.addData("target:", TARGET);

        if (gamepad1.touchpadWasPressed()) {
            driveTrain.snippetGoHome();
        }

        telemetry.update();

        outtake.moveTurretToPosition(Integer.valueOf(Math.toDegrees(follower.pose().heading())));
    }
}
