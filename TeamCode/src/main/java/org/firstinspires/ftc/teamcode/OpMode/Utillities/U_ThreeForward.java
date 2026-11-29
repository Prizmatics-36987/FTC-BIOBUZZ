package org.firstinspires.ftc.teamcode.OpMode.Utillities;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Utility;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Utility(name="U_ThreeForward")
public class U_ThreeForward extends OpMode {
    Follower follower;

    final PoseFactory poseFactory = PoseFactory.degrees();

    final Pose start = poseFactory.of(10, 10, 90);
    final Pose point1 = poseFactory.of(10, 80, 90);

    boolean forward = true;
    long startTime = 0;

    final Path paths = Paths.path(
            Paths.line(start, point1).linear(start, point1)
    );

    final Path paths2 = Paths.path(
            Paths.line(point1, start).linear(point1, start)
    );

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();
    }

    @Override
    public void start() {
        startTime = System.currentTimeMillis();
        follower.follow(paths);
    }

    @Override
    public void loop() {
        follower.update();

        if (!follower.isBusy()) {
            forward = !forward;

            if (forward) {
                forward = false;
                long finish = System.currentTimeMillis();
                long timeElapsed = finish - startTime;
                telemetry.addData("time: ", timeElapsed);
                requestOpModeStop();
            } else {
                long finish = System.currentTimeMillis();
                long timeElapsed = finish - startTime;
                telemetry.addData("time: ", timeElapsed);

                startTime = System.currentTimeMillis();
                follower.follow(paths2);
            }
        }
    }
}