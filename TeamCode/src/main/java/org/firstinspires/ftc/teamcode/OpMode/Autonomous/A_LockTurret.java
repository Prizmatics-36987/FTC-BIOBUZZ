            package org.firstinspires.ftc.teamcode.OpMode.Autonomous;

            import com.acmerobotics.dashboard.config.Config;
            import com.pedropathing.api.PoseFactory;
            import com.pedropathing.follower.Follower;
            import com.pedropathing.math.Pose;
            import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
            import com.qualcomm.robotcore.eventloop.opmode.OpMode;

            import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
            import org.firstinspires.ftc.teamcode.SubSystems.Sub_DriveTrain;
            import org.firstinspires.ftc.teamcode.SubSystems.Sub_Turret;

            @Config
            @Autonomous(name="A_LockTurret", group = "Linear OpMode")
            public class A_LockTurret extends OpMode {
                private Sub_DriveTrain driveTrain;
                private Sub_Turret turret;
                private Follower follower;
                private PoseFactory poseFactory = PoseFactory.degrees();
                private Pose startPose = poseFactory.of(10, 10, 90);
                private Pose hivePose = poseFactory.of(35, 35, 90);

                @Override
                public void init() {
                    turret = new Sub_Turret(hardwareMap);
                    driveTrain = new Sub_DriveTrain(hardwareMap, gamepad1);
                    follower = driveTrain.getFollower();
                    follower.setPose(startPose);
                }

                @Override
                public void loop() {
                    follower.update();

                    Pose pose = follower.pose();

                    double targetHeading = Math.atan2(hivePose.y() - pose.y(), hivePose.x() - pose.x());
                    targetHeading = Math.toDegrees(targetHeading - pose.heading());
                    double delta = AngleUnit.normalizeDegrees(targetHeading - turret.getTurretCurrentPositionInDegrees());
                    turret.moveToTarget(delta + turret.getTurretCurrentPositionInDegrees());

                    driveTrain.drive();
                    telemetry.update();
                }
            }
