package org.firstinspires.ftc.teamcode.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@Autonomous(name="AutoP1-Red", group="Concept")
public class AutoP1 extends LinearOpMode{
    DcMotor right_front;
    DcMotor left_front;
    DcMotor right_back;
    DcMotor left_back;
    DcMotor assist;
    DcMotor launch;
    DcMotor intake;
    Servo blocker;
    CRServo left_front_assist = null;
    CRServo right_front_assist = null;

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
        left_front_assist = hardwareMap.crservo.get("left_front_assist");
        right_front_assist = hardwareMap.crservo.get("right_front_assist");

        intake.setDirection(DcMotor.Direction.REVERSE);
        left_front.setDirection(DcMotor.Direction.REVERSE);
        left_back.setDirection(DcMotor.Direction.REVERSE);
        right_front.setDirection(DcMotor.Direction.FORWARD);
        right_back.setDirection(DcMotor.Direction.FORWARD);

        blocker.setPosition(0.1);

        waitForStart();

        sleep(100);

        // Move backward to a position where shooting is possible
        DriveBackward(1);

        sleep(250);

        RotateRight(0.4);

        sleep(5);

        // Stop the backward motion and shoot inventory
        StopMotion();
        ShootCollection();

        sleep(3000);

        StopMotion();
        RotateRight(0.5);

        sleep(250);

        StopMotion();
        DriveBackward(0.5);

        sleep(300);

        StopMotion();
        DriveRight(1);

        sleep(300);

        StopMotion();

        StopMotion();
        assist.setPower(-0.35);
        intake.setPower(-1);
        right_front_assist.setPower(1);
        left_front_assist.setPower(-1);
        DriveForward(0.2);

        sleep(3100);

        StopMotion();
        intake.setPower(-0.6);
        right_front_assist.setPower(0.8);
        left_front_assist.setPower(-0.8);

        sleep(800);

        StopMotion();
        DriveBackward(1);

        sleep(300);

        StopMotion();
        DriveLeft(0.8);

        sleep(700);

        StopMotion();
        RotateLeft(0.4);

        sleep(210);

        StopMotion();
        DriveBackward(0.3);

        sleep(200);

        StopMotion();
        ShootCollection();

        sleep(4100);

        StopMotion();
        RotateRight(0.4);

        sleep(210);

        StopMotion();
        DriveBackward(1);

        sleep(100);

        StopMotion();
        DriveRight(0.6);

        sleep(1540);

        StopMotion();
        assist.setPower(-0.5);
        intake.setPower(-0.9);
        right_front_assist.setPower(0.8);
        left_front_assist.setPower(-0.8);
        DriveForward(0.24);

        sleep(3200);

        StopMotion();
        intake.setPower(-0.6);
        right_front_assist.setPower(0.8);
        left_front_assist.setPower(-0.8);

        sleep(1000);

        StopMotion();
        DriveBackward(1);

        sleep(300);

        StopMotion();
        DriveLeft(0.6);

        sleep(1540);

        StopMotion();
        RotateLeft(0.22);

        sleep(210);

        StopMotion();
        ShootCollection();

        sleep(4000);

        StopMotion();
        DriveRight(1);

        sleep(300);

        StopMotion();
    }
    public void DriveForward(double multiplyer) {

        left_front.setPower(multiplyer);
        left_back.setPower(multiplyer);
        right_front.setPower(multiplyer);
        right_back.setPower(multiplyer);
    }
    public void DriveBackward(double multiplyer) {
        left_front.setPower(-multiplyer);
        left_back.setPower(-multiplyer);
        right_front.setPower(-multiplyer);
        right_back.setPower(-multiplyer);
    }
    public void DriveLeft(double multiplyer) {
        left_front.setPower(-multiplyer);
        left_back.setPower(multiplyer);
        right_front.setPower(multiplyer);
        right_back.setPower(-multiplyer);
    }
    public void DriveRight(double multiplyer) {
        left_front.setPower(multiplyer);
        left_back.setPower(-multiplyer);
        right_front.setPower(-multiplyer);
        right_back.setPower(multiplyer);
    }
    public void RotateLeft(double multiplyer) {
        left_front.setPower(-multiplyer);
        left_back.setPower(-multiplyer);
        right_front.setPower(multiplyer);
        right_back.setPower(multiplyer);
    }
    public void RotateRight(double multiplyer) {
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
        blocker.setPosition(0.1);
        right_front_assist.setPower(0);
        left_front_assist.setPower(0);
    }
    public void ShootCollection() {
        blocker.setPosition(0.8);
        launch.setPower(-0.9);
        sleep(1000);
        assist.setPower(-0.5);
        sleep(500);
        intake.setPower(-0.2);
    }
}