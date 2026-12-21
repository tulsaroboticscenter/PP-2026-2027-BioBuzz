package org.firstinspires.ftc.teamcode.opModes.Auto;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Hardware.Intake;
import org.firstinspires.ftc.teamcode.Hardware.Launcher;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "Pedro Red Up", group = "Auto",preselectTeleOp = "BioBuzz Teleop")
//@Disabled

public class PedroRedUp extends OpMode {
    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private Intake intake = new Intake();
    private Launcher launcher = new Launcher();


    // our poses
    private final Pose startPose = poseFactory.of(50.2808, 8.1868, 270);
    private final Pose path1 = poseFactory.of(16.75, 82.75, 0);
    private final Pose path1Control1 = poseFactory.of(13.4028, 32.2695, 0);
    private final Pose point2Start = poseFactory.of(16.75, 82.75, 0);
    private final Pose point2 = poseFactory.of(4.75, 82.75, 0);
    private final Pose point3Start = poseFactory.of(4.75, 82.75, 0);
    private final Pose point3 = poseFactory.of(4.75, 100.75, 0);
    private final Pose point4Start = poseFactory.of(4.75, 100.75, 0);
    private final Pose point4 = poseFactory.of(10.75, 100.75, 0);

    public Path path1() {
        return Paths.curve(startPose, path1Control1, path1).linear(startPose, path1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.line(point4Start, point4).linear(point4Start, point4);
    }

    private double launchDelay = 5; // time allowed for launch

    double intakePower;
    private ElapsedTime opmodeRuntime = new ElapsedTime();
    private ElapsedTime launcherTime = new ElapsedTime();

    enum PATHSTATE {
        LAUNCH_POLLEN,
        FOLLOW_PATH,
        FINISHED
    }
    PATHSTATE pathState = PATHSTATE.LAUNCH_POLLEN;

    public void init(){
    intake.init(hardwareMap);
    launcher.init(hardwareMap);

    follower = Constants.create(hardwareMap);
    follower.setPose(startPose);
    }

    public void init_loop(){

    }

    public void start(){
        opmodeRuntime.reset();
    }

    public void loop(){

        switch (pathState) {
            case LAUNCH_POLLEN:
                launch();
                pathState = PATHSTATE.FOLLOW_PATH;
                launcher.launcher.setVelocity(0);   // turn off launcher


                break;
            case FOLLOW_PATH:
                follower.follow(path1());
                while (follower.following()) {
                    follower.update();
                }
                follower.follow(path2());
                while (follower.following()) {
                    follower.update();
                }
                follower.follow(path3());
                while (follower.following()) {
                    follower.update();
                }
                follower.follow(path4());
                while (follower.following()) {
                    follower.update();
                }
                pathState=PATHSTATE.FINISHED;
                break;
            case FINISHED:
                telemetry.addLine("path finished");
                break;
            default: // final state
                telemetry.addLine("path fail");

        }


    }
    void launch() {
        launcherTime.reset();
        while (launcherTime.seconds() < launchDelay) {

            if (launcher.launcher.getVelocity() >= launcher.LAUNCHER_TARGET_VELOCITY) {
                launcher.windmillServo.setPower(1);
                //  intakePower += 0.5;
                //   telemetry.addData("launcher ", launcher.getVelocity());
            }
        }
        launcher.windmillServo.setPower(0);
        launcher.launcher.setVelocity(0);


    }

}

