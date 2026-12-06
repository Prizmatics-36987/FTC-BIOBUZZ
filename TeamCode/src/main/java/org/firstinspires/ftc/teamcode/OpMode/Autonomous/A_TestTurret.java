package org.firstinspires.ftc.teamcode.OpMode.Autonomous;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.SubSystems.Sub_DriveTrain;
import org.firstinspires.ftc.teamcode.SubSystems.Sub_Outtake;

@Config
@Autonomous(name="A_TestTurret", group="Linear OpMode")
public class A_TestTurret extends OpMode {
    Sub_DriveTrain driveTrain;
    Sub_Outtake outtake;

    public int TARGET = 0;

    @Override
    public void init() {
        driveTrain = new Sub_DriveTrain(hardwareMap, gamepad1);
        outtake = new Sub_Outtake(hardwareMap);

        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
    }

    @Override
    public void loop() {
        TARGET = (int) -driveTrain.getHeading();

        telemetry.addData("pos: ", outtake.getTurretPositionInDegrees());
        telemetry.addData("target:", TARGET);
        telemetry.addData("heading:", driveTrain.getHeading());

        if (gamepad1.touchpadWasPressed()) {
            driveTrain.snippetGoHome();
        }

        driveTrain.drive();

        telemetry.update();

        outtake.moveTurretToPosition(TARGET);
    }
}
