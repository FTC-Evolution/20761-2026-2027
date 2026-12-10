package org.firstinspires.ftc.teamcode.main;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
public class Auto {
private DcMotor shoot;
private DcMotor leftDrive;
    private DcMotor rightDrive;
    private DcMotor leftDrove;
    private DcMotor rightDrove;

private LinearOpMode opMode;

    public void init(LinearOpMode opMode) {
        this.opMode = opMode;
        shoot = opMode.hardwareMap.get(DcMotor.class, "shoot");
    }

    public void run() {

            shoot.setPower(1.0);
           opMode.sleep(500);
        shoot.setPower(0.0);
        shoot.setPower(1.0);
        opMode.sleep(500);
        shoot.setPower(0.0);
        shoot.setPower(1.0);
        opMode.sleep(500);
        shoot.setPower(0.0);
        shoot.setPower(1.0);
        opMode.sleep(500);
        shoot.setPower(0.0);
        leftDrive.setPower(1);
        leftDrive.setPower(1);
        leftDrive.setPower(1);
        leftDrive.setPower(1);

        }

    void setMode(){}
}

