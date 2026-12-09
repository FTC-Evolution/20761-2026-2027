package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Servo {
    OpMode opMode;
    private com.qualcomm.robotcore.hardware.Servo servoPos;
    private com.qualcomm.robotcore.hardware.Servo servoPos2;
    private boolean toggle;
    void init(OpMode opMode) {
        this.opMode = opMode;
        servoPos = opMode.hardwareMap.get(com.qualcomm.robotcore.hardware.Servo.class, "servo_pos");
        servoPos2 = opMode.hardwareMap.get(com.qualcomm.robotcore.hardware.Servo.class, "servo_pos2");
        toggle = false;
    }

    public void ramp() {
        if (opMode.gamepad1.aWasPressed()) {
           toggle = !toggle;
        }
        if (toggle){
            moveServo(180.0);
            opMode.telemetry.addLine("servoing up");
        } else{
            moveServo(0.0);
            opMode.telemetry.addLine("servoing down");
        }
        opMode.telemetry.update();
    }
    private void moveServo(double angle){
        servoPos.setPosition(angle/270.0);
        servoPos2.setPosition(1.0-(angle/270.0));
    }
}