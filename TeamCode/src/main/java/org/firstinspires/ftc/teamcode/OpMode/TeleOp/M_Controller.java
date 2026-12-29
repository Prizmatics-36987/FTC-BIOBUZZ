package org.firstinspires.ftc.teamcode.OpMode.TeleOp;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.SubSystems.Sub_DriveTrain;
import org.firstinspires.ftc.teamcode.SubSystems.Sub_Intake;
import org.firstinspires.ftc.teamcode.SubSystems.Sub_Outtake;
import org.firstinspires.ftc.teamcode.SubSystems.Sub_Transfer;

@TeleOp(name="M_Controller", group="Linear OpMode")
public class M_Controller extends OpMode {
    Sub_DriveTrain driveTrain;
    Sub_Intake intake;
    Sub_Outtake outtake;

    Sub_Transfer transfer;

    boolean intake_active = false;
    boolean outtake_active = false;

    boolean transfer_active = false;

    final double INTAKE_POWER = 0.75;
    double outtakePower = 0.40;
    final double TRANSFER_POWER = 1.0;

    Pose start = Sub_DriveTrain.poseFactory.of(132, 36, 90);

    @Override
    public void init() {
        driveTrain = new Sub_DriveTrain(hardwareMap, gamepad1);
        driveTrain.setPose(start);
        intake = new Sub_Intake(hardwareMap);
        outtake = new Sub_Outtake(hardwareMap);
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

        telemetry.addData("x: ", pose.x());
        telemetry.addData("y: ", pose.y());
        telemetry.addData(
                "heading (deg): ",
                Math.toDegrees(
                        pose.heading()
                ) < 180 ? Math.toDegrees(pose.heading()) : (Math.toDegrees(pose.heading()) - 360)
        );
        telemetry.addData("Transfer Active: ", transfer_active);
        telemetry.addData("Outtake Active: ", outtake_active);
        telemetry.addData("Intake Active: ", intake_active);
        telemetry.addData("Intake Power (constant): ", INTAKE_POWER);
        telemetry.addData("Transfer Power (constant): ", TRANSFER_POWER);
        telemetry.addData("Outtake Power: ", outtakePower);
        telemetry.update();
    }
}
