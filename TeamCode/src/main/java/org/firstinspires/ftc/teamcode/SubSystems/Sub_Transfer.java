package org.firstinspires.ftc.teamcode.SubSystems;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Sub_Transfer {
    private final CRServo transfer;

    public Sub_Transfer(HardwareMap hardwareMap) {
        transfer = hardwareMap.crservo.get("transfer");
        transfer.setDirection(CRServo.Direction.REVERSE);
    }

    public void setPower(double power) {
        assert power >= -1.0;
        assert power <=  1.0;
        transfer.setPower(power);
    }
    public double getPower() {
        return transfer.getPower();
    }

    public void stop() {
        transfer.setPower(0.0);
    }
}
