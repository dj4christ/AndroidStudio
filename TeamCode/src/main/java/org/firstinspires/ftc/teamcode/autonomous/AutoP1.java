package org.firstinspires.ftc.teamcode.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DcMotorController;

import org.firstinspires.ftc.teamcode.teleop.DriverControl;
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
        left_front_assist = hardwareMap.crservo.get("left_front_assist");
        right_front_assist = hardwareMap.crservo.get("right_front_assist");

        intake.setDirection(DcMotor.Direction.REVERSE);
        left_front.setDirection(DcMotor.Direction.REVERSE);
        left_back.setDirection(DcMotor.Direction.REVERSE);
        right_front.setDirection(DcMotor.Direction.FORWARD);
        right_back.setDirection(DcMotor.Direction.FORWARD);
        multiplyer = 0.3;

        blocker.setPosition(0.1);

        waitForStart();

        sleep(100);

        // Move backward to a position where shooting is viable
        DriveBackward();

        sleep(1200);

        launch.setPower(-0.9);
        RotateRight();

        sleep(10);

        // Stop the backward motion and shoot inventory
        StopMotion();
        ShootCollection();

        sleep(3900);

        StopMotion();
        RotateRight();

        sleep(250);

        StopMotion();
        DriveRight();

        sleep(1700);

        StopMotion();

        StopMotion();
        assist.setPower(-0.5);
        intake.setPower(-0.9);
        right_front_assist.setPower(-0.8);
        left_front_assist.setPower(0.8);
        DriveForward();

        sleep(2650);

        StopMotion();
        intake.setPower(-0.6);
        right_front_assist.setPower(-0.8);
        left_front_assist.setPower(0.8);

        sleep(500);

        StopMotion();
        DriveBackward();

        sleep(1000);

        StopMotion();
        DriveLeft();

        sleep(2000);

        StopMotion();
        ShootCollection();

        sleep(4000);

        StopMotion();
        RotateRight();

        sleep(250);

        StopMotion();
        DriveRight();

        sleep(1700);

        StopMotion();
        assist.setPower(-0.5);
        intake.setPower(-0.9);
        right_front_assist.setPower(0.8);
        left_front_assist.setPower(0.8);
        DriveForward();

    }
    public void DriveForward() {

        left_front.setPower(0.2);
        left_back.setPower(0.2);
        right_front.setPower(0.2);
        right_back.setPower(0.2);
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
        right_front.setPower(multiplyer);
        right_back.setPower(-multiplyer);
    }
    public void DriveRight() {
        left_front.setPower(multiplyer);
        left_back.setPower(-multiplyer);
        right_front.setPower(-multiplyer);
        right_back.setPower(multiplyer);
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