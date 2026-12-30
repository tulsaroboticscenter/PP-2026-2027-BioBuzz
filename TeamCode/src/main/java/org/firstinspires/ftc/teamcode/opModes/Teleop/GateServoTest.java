package org.firstinspires.ftc.teamcode.opModes.Teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Hardware.Launcher;

@TeleOp(name = "GateServo Test", group = "Teleop")
//@Disabled
public class GateServoTest extends OpMode {
    private Launcher launcher = new Launcher();
    private double gatePosition = 0.0;
    private double gateValue = 0.0;

    public void init(){
        launcher.init(hardwareMap);
    }

    public void loop(){
        telemetry.addLine("A = Open");
        telemetry.addLine("B = Closed");
        telemetry.addLine("DPad up/down to change close value");
        telemetry.addLine(" ");


        if (gamepad1.aWasPressed()) {
            launcher.gateServo.setPosition(launcher.GATE_OPEN);
        }
        if (gamepad1.bWasPressed()) {
            launcher.gateServo.setPosition(gateValue);
        }
        if (gamepad1.dpadUpWasPressed() && gateValue < 1.0){
            gateValue += 0.05;
        }
        if (gamepad1.dpadDownWasPressed() && gateValue > 0.0){
            gateValue -= 0.05;
        }

    gatePosition = launcher.gateServo.getPosition();
    telemetry.addData("Gate position",gatePosition)   ;
    telemetry.addData("Open Value",gateValue)   ;

    }

}
