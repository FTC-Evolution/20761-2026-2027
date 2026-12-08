package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

public class Shooter {
    DcMotor shoot;
    OpMode opMode;

    public void init(OpMode opMode) {
        this.opMode = opMode;
        shoot = opMode.hardwareMap.get(DcMotor.class, "shoot");
    }

    public void shoot() {
        if (opMode.gamepad2.x) {
            shoot.setPower(1);
        } else {
            shoot.setPower(0);
        }
    }
}
