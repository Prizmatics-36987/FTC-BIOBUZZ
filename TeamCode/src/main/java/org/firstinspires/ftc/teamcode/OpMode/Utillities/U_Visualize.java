package org.firstinspires.ftc.teamcode.OpMode.Utillities;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Utility;

import org.firstinspires.ftc.teamcode.SubSystems.Sub_Vision;
import org.firstinspires.ftc.vision.VisionPortal;

@Utility(name="U_Visualize")
public class U_Visualize extends OpMode {
    @Override
    public void init() {
        Sub_Vision vision = new Sub_Vision();
        VisionPortal visionPortal = vision.getVisionPortal(hardwareMap);
    }

    @Override
    public void loop() {}
}
