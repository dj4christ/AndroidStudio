package org.firstinspires.ftc.teamcode.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DcMotorController;

import org.firstinspires.ftc.teamcode.teleop.DriverControl;
@Autonomous(name="AutoP1", group="Concept")
public class AutoP1 extends LinearOpMode{
    DcMotor right_front;
    DcMotor left_front;
    DcMotor right_back;
    DcMotor left_back;
    DcMotor assist;
    DcMotor launch;
    DcMotor intake;
    Servo blocker;
    double multiplyer;

    public void runOpMode() throws InterruptedException {

        // Gets left and right motors from the configuration file
        left_front = hardwareMap.dcMotor.get("left_front");
        right_front = hardwareMap.dcMotor.get("right_front");
        left_back = hardwareMap.dcMotor.get("left_back");
        right_back = hardwareMap.dcMotor.get("right_back");
        assist = hardwareMap.dcMotor.get("assist");
        launch = hardwareMap.dcMotor.get("launch");
        blocker = hardwareMap.servo.get("brake");
        intake = hardwareMap.dcMotor.get("intake");

        intake.setDirection(DcMotor.Direction.REVERSE);
        left_front.setDirection(DcMotor.Direction.REVERSE);
        left_back.setDirection(DcMotor.Direction.REVERSE);
        right_front.setDirection(DcMotor.Direction.FORWARD);
        right_back.setDirection(DcMotor.Direction.FORWARD);
        multiplyer = 0.3;

        blocker.setPosition(0);

        waitForStart();

        sleep(2000);

        // Move forward with intake spinning

        DriveForward();
        intake.setPower(-0.8);

        sleep(2900);

        // Stop the forward motion and intake, and move backward
        StopMotion();
        DriveBackward();

        sleep(2000);

        StopMotion();
        RotateLeft();
        assist.setPower(-0.3);

        sleep(700);

        StopMotion();
        DriveForward();
        assist.setPower(-0.5);

        sleep(500);

        StopMotion();
        assist.setPower(-0.5);
        blocker.setPosition(0.8);
        launch.setPower(-0.8);

        sleep(2000);

        StopMotion();

    }
    public void DriveForward() {
        left_front.setPower(multiplyer);
        left_back.setPower(multiplyer);
        right_front.setPower(multiplyer);
        right_back.setPower(multiplyer);
    }
    public void DriveBackward() {
        left_front.setPower(-multiplyer);
        left_back.setPower(-multiplyer);
        right_front.setPower(-multiplyer);
        right_back.setPower(-multiplyer);
    }
    public void DriveLeft() {
        left_front.setPower(-multiplyer);
        left_back.setPower(multiplyer);
        right_front.setPower(-multiplyer);
        right_back.setPower(multiplyer);
    }
    public void DriveRight() {
        left_front.setPower(-multiplyer);
        left_back.setPower(-multiplyer);
        right_front.setPower(-multiplyer);
        right_back.setPower(-multiplyer);
    }
    public void RotateLeft() {
        left_front.setPower(-multiplyer);
        left_back.setPower(-multiplyer);
        right_front.setPower(multiplyer);
        right_back.setPower(multiplyer);
    }
    public void RotateRight() {
        left_front.setPower(multiplyer);
        left_back.setPower(multiplyer);
        right_front.setPower(-multiplyer);
        right_back.setPower(-multiplyer);
    }
    public void StopMotion() {
        left_front.setPower(0);
        left_back.setPower(0);
        right_front.setPower(0);
        right_back.setPower(0);
        intake.setPower(0);
        assist.setPower(0);
        launch.setPower(0);
        blocker.setPosition(0);
    }
}