package org.firstinspires.ftc.teamcode.test;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
public class TestBenchServo {


    private Servo servoPos;
    private Servo servoPos2;


    public void init(HardwareMap hwMap) {
        servoPos = hwMap.get(Servo.class, "servo_pos");
        servoPos2 = hwMap.get(Servo.class, "servo_pos2");
    }

public void setServoPos(double angle){
    servoPos.setPosition(angle);


}

public void setServoPos2(double angle){
    servoPos2.setPosition(angle);
}
}