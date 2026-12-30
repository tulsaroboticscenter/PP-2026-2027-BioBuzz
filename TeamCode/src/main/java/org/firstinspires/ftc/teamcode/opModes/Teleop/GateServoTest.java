package org.firstinspires.ftc.teamcode.opModes.Teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Hardware.Launcher;

@TeleOp(name = "GateServo Test", group = "Teleop")
//@Disabled
public class GateServoTest extends OpMode {
    private Launcher launcher = new Launcher();

    public void init(){
        launcher.init(hardwareMap);
    }

    public void loop(){
        if (gamepad1.aWasPressed()) {
            launcher.gateServo.setPosition(launcher.GATE_CLOSED);
        }
        if (gamepad1.xWasPressed()) {
            launcher.gateServo.setPosition(launcher.GATE_OPEN);
        }

    }

}
