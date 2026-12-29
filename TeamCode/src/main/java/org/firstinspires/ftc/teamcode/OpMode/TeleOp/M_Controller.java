package org.firstinspires.ftc.teamcode.OpMode.TeleOp;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.SubSystems.Sub_DriveTrain;
import org.firstinspires.ftc.teamcode.SubSystems.Sub_Intake;
import org.firstinspires.ftc.teamcode.SubSystems.Sub_Outtake;
import org.firstinspires.ftc.teamcode.SubSystems.Sub_Transfer;
import org.firstinspires.ftc.teamcode.SubSystems.Sub_Turret;

@TeleOp(name="M_Controller", group="Linear OpMode")
public class M_Controller extends OpMode {
    Sub_DriveTrain driveTrain;
    Sub_Intake intake;
    Sub_Outtake outtake;
    Sub_Turret turret;

    Sub_Transfer transfer;

    boolean intake_active = false;
    boolean outtake_active = false;

    boolean transfer_active = false;

    final double INTAKE_POWER = 0.75;
    double outtakePower = 0.40;
    final double TRANSFER_POWER = 1.0;

    private final Pose hivePose = PoseFactory.degrees().of(35, 35, 90);

    @Override
    public void init() {
        driveTrain = new Sub_DriveTrain(hardwareMap, gamepad1);
        intake = new Sub_Intake(hardwareMap);
        outtake = new Sub_Outtake(hardwareMap);
        turret = new Sub_Turret(hardwareMap);
        transfer = new Sub_Transfer(hardwareMap);
        transfer = new Sub_Transfer(hardwareMap);
    }

    @Override
    public void loop() {
        driveTrain.drive();

        if (gamepad1.triangleWasPressed()) {
            intake_active = !intake_active;
            intake.setPower(intake_active ? INTAKE_POWER : 0);
        }

        if (gamepad1.circleWasPressed()) {
            outtake_active = !outtake_active;
            outtake.setPower(outtake_active ? outtakePower : 0);
        }

        if (gamepad1.squareWasPressed()) {
            transfer_active = !transfer_active;
            transfer.setPower(transfer_active ? TRANSFER_POWER : 0);
        }

        Pose pose = driveTrain.getFollower().pose();

        double targetHeading = Math.atan2(hivePose.y() - pose.y(), hivePose.x() - pose.x());
        targetHeading = Math.toDegrees(targetHeading - pose.heading());
        double delta = AngleUnit.normalizeDegrees(targetHeading - turret.getTurretCurrentPositionInDegrees());
        turret.moveToTarget(delta + turret.getTurretCurrentPositionInDegrees());

        telemetry.addData("Pose: ", pose);
        telemetry.addData("Transfer Active: ", transfer_active);
        telemetry.addData("Outtake Active: ", outtake_active);
        telemetry.addData("Intake Active: ", intake_active);
        telemetry.addData("Intake Power (constant): ", INTAKE_POWER);
        telemetry.addData("Transfer Power (constant): ", TRANSFER_POWER);
        telemetry.addData("Outtake Power: ", outtakePower);
        telemetry.update();
    }
}
