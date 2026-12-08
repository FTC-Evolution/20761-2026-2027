package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Servo {
    OpMode opMode;
    private com.qualcomm.robotcore.hardware.Servo servoPos;
    private com.qualcomm.robotcore.hardware.Servo servoPos2;

    void init(OpMode opMode) {
        this.opMode = opMode;
        servoPos = opMode.hardwareMap.get(com.qualcomm.robotcore.hardware.Servo.class, "servo_pos");
        servoPos2 = opMode.hardwareMap.get(com.qualcomm.robotcore.hardware.Servo.class, "servo_pos2");
    }
    public void ramp() {
        if (opMode.gamepad1.a) {
            moveServo(0.0);
            opMode.telemetry.addLine("servoing");
            opMode.telemetry.update();
        } else if (opMode.gamepad1.b) {
            moveServo(45.0);
        }
    }
    private void moveServo(double angle){
        servoPos.setPosition(angle/230.0);
        servoPos2.setPosition((180.0-angle)/230.0);
    }
}