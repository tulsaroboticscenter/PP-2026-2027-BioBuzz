package org.firstinspires.ftc.teamcode.opModes.Teleop;
/*
adapted from gobilda & brogan Pratt
*/

/*   MIT License
 *   Copyright (c) [2026] [Base 10 Assets, LLC]
 *
 *   Permission is hereby granted, free of charge, to any person obtaining a copy
 *   of this software and associated documentation files (the "Software"), to deal
 *   in the Software without restriction, including without limitation the rights
 *   to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 *   copies of the Software, and to permit persons to whom the Software is
 *   furnished to do so, subject to the following conditions:

 *   The above copyright notice and this permission notice shall be included in all
 *   copies or substantial portions of the Software.

 *   THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 *   IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 *   FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 *   AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 *   LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 *   OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 *   SOFTWARE.
 */

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.teamcode.Hardware.DriveTrain;
import org.firstinspires.ftc.teamcode.Hardware.Intake;
import org.firstinspires.ftc.teamcode.Hardware.Launcher;
import org.firstinspires.ftc.teamcode.Hardware.PinPoint;


@TeleOp(name = "PIDF Tuner", group = "Teleop")
//@Disabled
public class PIDFtuner extends OpMode {

    // Declare OpMode members.
    private Launcher launcher = new Launcher();

    double PID_P = 0.0;
    double PID_I = 0.0;
    double PID_D = 0.0;
    double PID_F = 0.0;
    PIDFCoefficients pidf = new PIDFCoefficients(PID_P,PID_I,PID_D,PID_F);

    double[] stepSizes= {10.0,1.0,0.1,0.01};
    int stepIndex = 1;

    double test_low_velocity = 1000;
    double test_target_velocity = 1305;
    double test_velocity = test_target_velocity;

    /*
     * Code to run ONCE when the driver hits INIT
     */
    @Override
    public void init() {
        launcher.init(hardwareMap);

        PIDFCoefficients pidOrig = launcher.launcher.getPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER);
        launcher.launcher.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,pidf);

        /*
         * Tell the driver that initialization is complete.
         */
        telemetry.addData("Status", "Initialized");

        telemetry.addLine(" ");
        telemetry.addData("P (orig)", "%.0f", pidOrig.p);
        telemetry.addData("F (orig)", "%.0f", pidOrig.f);
    }

    /*
     * Code to run REPEATEDLY after the driver hits INIT, but before they hit START
     */
    @Override
    public void init_loop() {
    }

    /*
     * Code to run ONCE when the driver hits START
     */
    @Override
    public void start() {
    }

    /*
     * Code to run REPEATEDLY after the driver hits START but before they hit STOP
     */
    @Override
    public void loop() {


        if (gamepad1.yWasPressed()) {
            if (test_velocity == test_target_velocity) {
                test_velocity = test_low_velocity;
            } else {
                test_velocity = test_target_velocity;
            }
        }

        if (gamepad1.bWasPressed()){
            stepIndex = (stepIndex + 1) % stepSizes.length;
        }

        // change PID_F values
        if (gamepad1.dpadRightWasPressed()) {
           PID_F += stepSizes[stepIndex];
        }
        if (gamepad1.dpadLeftWasPressed()) {
            PID_F -= stepSizes[stepIndex];
        }


        // change PID_P values
        if (gamepad1.dpadUpWasPressed()) {
            PID_P += stepSizes[stepIndex];
        }
        if (gamepad1.dpadDownWasPressed()) {
            PID_P -= stepSizes[stepIndex];
        }

        PIDFCoefficients pidf = new PIDFCoefficients(PID_P,PID_I,PID_D,PID_F);
        launcher.launcher.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,pidf);
        launcher.launcher.setVelocity(test_velocity);

        double curVelocity = launcher.launcher.getVelocity();
        double error = test_velocity - curVelocity;

        telemetry.addData("Target Velocity","%.4f",test_velocity);
        telemetry.addData("Current Velocity ","%.4f",curVelocity);
        telemetry.addData("Error ","%.4f",error);
        telemetry.addLine("--------------------------------------");
        telemetry.addData("P (current)", "%.04f", pidf.p);
        telemetry.addData("F (current)", "%.04f", pidf.f);
        telemetry.addData("Step Size ", "%.04f", stepSizes[stepIndex]);
    }

    /*
     * Code to run ONCE after the driver hits STOP
     */
    @Override
    public void stop() {
    }




}
