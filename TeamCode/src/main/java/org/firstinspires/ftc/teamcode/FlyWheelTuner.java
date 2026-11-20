package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDCoefficients;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@TeleOp
public class FlyWheelTuner extends OpMode {
    public DcMotorEx flywheelMotor;

    public double highVvelocity = 1150;
    public double lowVelocity = 950;
    double curTargetVelocity = highVvelocity;
    double F = 0;
    double P = 0;
    double[] stepSizes = {10.0, 1.0, 0.1, 0.001, 0.001};
    int stepIndex = 1;

    public static int LAUNCHER_TARGET_VELOCITY = 1150;
    public static int LAUNCHER_MIN_VELOCITY = 950;


    @Override
    public void init() {


        flywheelMotor= hardwareMap.get(DcMotorEx.class, "launcher");


        flywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheelMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        PIDFCoefficients pidCoefficients = new PIDFCoefficients(P, 0, 0, F);
        flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidCoefficients);
        telemetry.addLine("Init complete");


    }


    public void loop() {
        if (gamepad1.yWasPressed()) {
            if (curTargetVelocity == highVvelocity) {
                curTargetVelocity = lowVelocity;
            }

            } else {
                curTargetVelocity = highVvelocity;
            }


            if (gamepad1.bWasPressed()) {
                stepIndex = (stepIndex + 1) % stepSizes.length;
            }
            if (gamepad1.dpadLeftWasPressed()) {
                F -= stepSizes[stepIndex];
            }
            if (gamepad1.dpadRightWasPressed()) {
                F += stepSizes[stepIndex];

            }
            if (gamepad1.dpadDownWasPressed()) {
                P += stepSizes[stepIndex];
            }
            if (gamepad1.dpadUpWasPressed()) {
                P -= stepSizes[stepIndex];
            }




            PIDFCoefficients pidCoefficients = new PIDFCoefficients(P,0,0,F);
            flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidCoefficients);

            flywheelMotor.setVelocity(curTargetVelocity);
            double curVelocity = flywheelMotor.getVelocity();
            double error = curTargetVelocity - curVelocity;
            telemetry.addData("Target Velocity", curTargetVelocity);
            telemetry.addData("Current Velocity", "%.2f",error);
            telemetry.addData("Error", "%.2f",error);
            telemetry.addLine("------------------------");
            telemetry.addData("Tuning P", "%.4f (D-Pad U/D",P);
            telemetry.addData("Tuning F", "%.4f (D-Pad L/R",F);
            telemetry.addData("Step Size","%.4f(B Button",stepSizes[stepIndex]);












    }


}