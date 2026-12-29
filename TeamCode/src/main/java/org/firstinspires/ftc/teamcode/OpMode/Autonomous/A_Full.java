package org.firstinspires.ftc.teamcode.OpMode.Autonomous;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.SubSystems.Sub_Intake;
import org.firstinspires.ftc.teamcode.SubSystems.Sub_Outtake;
import org.firstinspires.ftc.teamcode.SubSystems.Sub_Transfer;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name="A_Full", group="Linear OpMode")
public class A_Full extends OpMode {
    Follower follower;
    final PoseFactory poseFactory = PoseFactory.degrees();

    final Pose startPose = poseFactory.of(132, 132, 270);
    final Pose shootingPose = poseFactory.of(82, 132, 270); // 2 inches left of center (x=82)
    final Pose intermediateEndPointPose = poseFactory.of(106, 132, 270);
    final Pose endPose = poseFactory.of(128, 52, 270);
    boolean startedPathToShootingPose = false;
    boolean startedPathFromShootingPose = false;
    boolean startedMotors = false;
    boolean startedTransfer = false;

    final long initTime = System.currentTimeMillis();

    Sub_Intake intake;
    Sub_Transfer transfer;
    Sub_Outtake outtake;

    final double INTAKE_POWER = 0.75;
    final double TRANSFER_POWER = 1.0;
    final double OUTTAKE_POWER = 0.40;

    private Path pathToShooting;
    private Path pathFromShooting;

    @Override
    public void init() {
        intake = new Sub_Intake(hardwareMap);
        transfer = new Sub_Transfer(hardwareMap);
        outtake = new Sub_Outtake(hardwareMap);

        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);

        pathToShooting = Paths.line(follower.pose(), shootingPose)
                .linear(follower.pose(), shootingPose);
    }

    @Override
    public void loop() {
        if (System.currentTimeMillis() - initTime < 10000) {
            if (!startedMotors) {
                intake.setPower(INTAKE_POWER);
                outtake.setPower(OUTTAKE_POWER);
                transfer.setPower(0);
                startedMotors = true;
            }
            if (!startedPathToShootingPose) {
                follower.follow(pathToShooting);
                startedPathToShootingPose = true;
            }
            if (!startedTransfer) {
                if (!follower.isBusy()) {
                    transfer.setPower(TRANSFER_POWER);
                    startedTransfer = true;
                }
            }
        } else {
            if (!startedPathFromShootingPose) {
                follower.stop();
                intake.stop();
                transfer.stop();
                outtake.stop();
                pathFromShooting = Paths.path(
                        Paths.line(follower.pose(), intermediateEndPointPose)
                                .linear(follower.pose(), intermediateEndPointPose),
                        Paths.line(intermediateEndPointPose, endPose)
                                .linear(intermediateEndPointPose, endPose)
                );
                follower.follow(pathFromShooting);
                startedPathFromShootingPose = true;
            }
        }
        telemetry.addData("Follower Busy: ", follower.isBusy());
        telemetry.addData("Intake Power: ", intake.getPower());
        telemetry.addData("Transfer Power: ", transfer.getPower());
        telemetry.addData("Outtake Power: ", outtake.getPower());
        telemetry.addData("Pose: ", follower.pose());
        follower.update();
    }
}
