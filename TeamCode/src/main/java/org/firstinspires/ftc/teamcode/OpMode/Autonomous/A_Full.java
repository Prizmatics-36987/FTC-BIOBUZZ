package org.firstinspires.ftc.teamcode.OpMode.Autonomous;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.SubSystems.Sub_DriveTrain;
import org.firstinspires.ftc.teamcode.SubSystems.Sub_Intake;
import org.firstinspires.ftc.teamcode.SubSystems.Sub_Outtake;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.concurrent.TimeUnit;

@Autonomous(name="A_Full", group="Linear OpMode")
public class A_Full extends OpMode {
    Follower follower;

    final PoseFactory poseFactory = PoseFactory.degrees();

    Sub_DriveTrain driveTrain;
    Sub_Intake intake;
    Sub_Outtake outtake;

    final Pose start = poseFactory.of(10, 10, 90);
    final Pose randPoint = poseFactory.of(60, 10, 90);
    final Pose shootPose1 = poseFactory.of(58, 20, 90);
    final Path paths1 = Paths.path(
            Paths.line(start, randPoint).linear(start, randPoint)
    );

    int path_counter = 0;
    double Tip_counter = 0;
    long total_time = 0;
    long start_t = System.currentTimeMillis();

    public void init() {
        intake = new Sub_Intake(hardwareMap);
        outtake = new Sub_Outtake(hardwareMap);
        driveTrain = new Sub_DriveTrain(hardwareMap, gamepad1);
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
    }

    public void loop() {
        if (total_time > 25000) {
            if (!follower.isBusy()) {
                driveTrain.snippetGoHome();
            }

            follower.update();

            return;
        }

        final Path paths2 = Paths.path(
                Paths.line(follower.pose(), shootPose1).linear(follower.pose(), shootPose1)
        );


        /*if (Tip_counter % 1 == 0.5)
            driveTrain.snippetShoot(Tip_counter - 0.5);
        else
            driveTrain.snippetShoot(Tip_counter);*/
        follower.follow(paths2);
        //outtake.setPower(0.75);
        Sleep();
        follower.follow(paths1); // path_gen(path_counter);
        intake.setPower(0.75);
        Sleep();
        intake.setPower(0);
        path_counter += 1;
        Tip_counter += 0.5;
        long finish = System.currentTimeMillis();

        total_time = finish - start_t;

        follower.update();
    }

//    @Override
//    public void loop() {
//        follower.update();

    /*
        follower.update();
        driveTrain.snippetShoot(0);
        Sleep();
        double Tip_counter = 0.5;
        long total_time = 0;
        long start = System.currentTimeMillis();
        while (total_time < 25000) {
            follower.update();
            follower.follow(paths1);
            intake.setPower(0.75);
            Sleep();
            if (Tip_counter % 1 == 0.5)
                driveTrain.snippetShoot(Tip_counter - 0.5);
            else
                driveTrain.snippetShoot(Tip_counter);
            Sleep();
            long finish = System.currentTimeMillis();
            total_time = finish - start;
            Tip_counter += 0.5;
        }
        driveTrain.snippetGoHome();
     */

    public void Sleep() {
        try {
            TimeUnit.SECONDS.sleep(5);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void path_gen(int num) {
        switch (num){
            case 0:
                follower.follow(paths1);
                break;
            // creat more path for every case follow a different one
        }
    }


    /*
        אוטונמי ראשי
            ברית - [X]
            עוד אופציות (מיקום וכו')
        [x] מקונטרולר ראשי
            שחקן שני (ספירת טיפים)
            זווית צריח ומקום ירייה [X]
     */
}
