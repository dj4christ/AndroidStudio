package org.firstinspires.ftc.teamcode.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import java.util.concurrent.RecursiveTask;

@Autonomous(name="AutoP2", group="Concept")
public class AutoP2 extends LinearOpMode{
    DcMotor right_front;
    DcMotor left_front;
    DcMotor right_back;
    DcMotor left_back;
    DcMotor assist;
    DcMotor launch;
    DcMotor intake;
    Servo blocker;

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

        blocker.setPosition(0);

        waitForStart();

        // Move backward to a position where shooting is viable
        DriveForward(0.7);

        sleep(2000);

        StopMotion();
        RotateRight(0.3);

        sleep(300);

        // Stop the backward motion and shoot inventory
        StopMotion();
        ShootCollection();

        sleep(4000);

        StopMotion();
        RotateRight(0.25);

        sleep(100);

        StopMotion();
        DriveBackward(1);

        sleep(1000);

        StopMotion();
        RotateRight(1);

        sleep(500);

        StopMotion();
        assist.setPower(-0.5);
        intake.setPower(-0.9);
        DriveForward(0.2);

        sleep(1500);

        StopMotion();
        intake.setPower(-0.6);

        sleep(300);

        StopMotion();
        DriveBackward(1);

        sleep(1000);

        StopMotion();
        RotateRight(1);

        sleep(300);

        StopMotion();
        ShootCollection();

        sleep(4000);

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
        blocker.setPosition(0);
    }
    public void ShootCollection() {
        blocker.setPosition(0.8);
        launch.setPower(-0.9);
        sleep(500);
        assist.setPower(-0.5);
        sleep(500);
        intake.setPower(-0.2);
    }
}