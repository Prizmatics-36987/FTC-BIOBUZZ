package org.firstinspires.ftc.teamcode.SubSystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Sub_Outtake {
    private final DcMotor outtakeLeft, outtakeRight;

    private final Sub_Turret turret;

    public Sub_Outtake(HardwareMap hardwareMap) {
        outtakeLeft = hardwareMap.dcMotor.get("outtake_left");
        outtakeRight = hardwareMap.dcMotor.get("outtake_right");

        setDirection(DcMotorSimple.Direction.FORWARD);

        outtakeLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        outtakeRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        turret = new Sub_Turret(hardwareMap);
    }

    public void setPower(double power) {
        outtakeLeft.setPower(power);
        outtakeRight.setPower(power);
    }

    public void setDirection(DcMotorSimple.Direction direction) {
        outtakeLeft.setDirection(direction);
        outtakeRight.setDirection(direction.inverted());
    }

    public DcMotorSimple.Direction getDirection() {
        return outtakeLeft.getDirection();
    }

    public void reverseDirection() {
        setDirection(getDirection().inverted());
    }

    public void moveTurretToPosition(int position) {
        turret.moveToPosition(position);
    }

    public int getTurretPosition() {
        return turret.getPosition();
    }

    public double getTurretPositionInDegrees() {
        return turret.getPositionInDegrees();
    }

    public void setProportional(double p){
        turret.setProportional(p);
    }

    public void setDerivative(double d){
        turret.setDerivative(d);
    }

    public void setIntegral(double i) {
        turret.setIntegral(i);
    }
}
