package org.firstinspires.ftc.teamcode.Hardware;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

public class Launcher {
    public DcMotorEx launcher = null;
    public CRServo windmillServo = null;
    public Servo gateServo = null;

    public final int LAUNCHER_TARGET_VELOCITY = 1230; //2678 RPM
 //   public final int LAUNCHER_MIN_VELOCITY = 1240; //2571 RPM

    public int launcher_target_velocity = 1230; //2678 RPM
//    public int launcher_min_velocity = 1240; //2571 RPM
//    public int launcher_max_velocity = 1300; //2571 RPM

    public final double GATE_CLOSED = 0.0;
    public final double GATE_OPEN = 0.25;
    public double gatePosition = 0.0;

    public void init(HardwareMap hwMap) {
        launcher = hwMap.get(DcMotorEx.class, "launcher");
        windmillServo = hwMap.get(CRServo.class, "windmillServo");
        gateServo = hwMap.get(Servo.class,"gateServo");

        launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        launcher.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(40, 0, 0, 12.5));
        windmillServo.setPower(0);
        windmillServo.setDirection(DcMotorSimple.Direction.FORWARD);

        gateServo.setDirection(Servo.Direction.FORWARD);
        gatePosition = GATE_CLOSED;
        gateServo.setPosition(gatePosition);

    }
}
