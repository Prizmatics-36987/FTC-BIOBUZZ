package org.firstinspires.ftc.teamcode.SubSystems;

import com.arcrobotics.ftclib.controller.PController;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class Sub_Turret {
    private final DcMotor motor;
    public final double ticksPerTurretDegree;
    public final double motorRotationPerTurretRotation  = 2.75;
    public final double ticksPerRev = 1425.1;

    private final PController pController;
    private final double p = 0.0089;
    public Sub_Turret(HardwareMap hardwareMap) {
        motor = hardwareMap.dcMotor.get("turret");
        motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        double ticksPerTurretRev = ticksPerRev * motorRotationPerTurretRotation;
        ticksPerTurretDegree = ticksPerTurretRev / 360;

        pController = new PController(p);
    }

    public void moveToTarget(double targetInDegrees) {
        double currentPos = getMotorCurrentPositionInTicks();
        double targetPos = targetInDegrees * ticksPerTurretDegree;

        double power = pController.calculate(currentPos, targetPos);
        power = Math.max(-1, Math.min(power, 1));

        motor.setPower(power);
    }

    public void updateProportional(double p) {
        pController.setP(p);
    }

    public double getMotorCurrentPositionInTicks() {
        return motor.getCurrentPosition();
    }

    public double getTurretCurrentPositionInDegrees() {
        return getMotorCurrentPositionInTicks() / ticksPerTurretDegree;
    }

    public void lookToPose(Pose currentPose, Pose targetPose) {
        double currentTurretPosition = getTurretCurrentPositionInDegrees();

        double targetHeading = Math.atan2(targetPose.y() - currentPose.y(), targetPose.x() - currentPose.x());
        double headingWithRobotOffset = Math.toDegrees(targetHeading - 90 - currentPose.heading());
        double delta = AngleUnit.normalizeDegrees(headingWithRobotOffset - currentTurretPosition);
        moveToTarget(delta + currentTurretPosition);
    }
}
