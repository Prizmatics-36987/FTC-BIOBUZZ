package org.firstinspires.ftc.teamcode.SubSystems;

import com.arcrobotics.ftclib.controller.PIDController;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;


public class Sub_Turret {

    private final PIDController pidController;

    private final double ticksToDegrees;

    private final DcMotor turretMotor;

    public Sub_Turret(HardwareMap hardwareMap) {
        double proportional = 0.01;
        double derivative = 0.0002;

        pidController = new PIDController(proportional, 0, derivative);
        turretMotor = hardwareMap.dcMotor.get("turret");

        turretMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        turretMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turretMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        ticksToDegrees = turretMotor.getMotorType().getTicksPerRev() / 360d;
    }

    public void moveToPosition(int positionDegrees) {
        double currentTicks = turretMotor.getCurrentPosition();
        double targetTicks = positionDegrees * ticksToDegrees;

        double pdCalculation = pidController.calculate(currentTicks, targetTicks);
        double power = Math.max(-1.0, Math.min(1.0, pdCalculation));

        turretMotor.setPower(power);
    }

    public int getPosition() {
        return turretMotor.getCurrentPosition();
    }

    public double getPositionInDegrees() {
        return turretMotor.getCurrentPosition() / ticksToDegrees;
    }

    public void setProportional(double p){
        pidController.setP(p);
    }

    public void setDerivative(double d){
        pidController.setD(d);
    }

    public void setIntegral(double i) {
        pidController.setI(i);
    }
}
