package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name="Teleop 1.0", group="Iterative Opmode")
public class DriverControl extends OpMode {
    // declare and initialize four DcMotors.
    private DcMotor front_left  = null;
    private DcMotor front_right = null;
    private DcMotor back_left   = null;
    private DcMotor back_right  = null;
    private Double multiplyer = null;
    private DcMotor intake = null;
    private DcMotor assist = null;
    private DcMotor launch = null;
    private Servo blocker = null;
    private CRServo left_front_assist = null;
    private CRServo right_front_assist = null;

    @Override
    public void init() {
        front_left = hardwareMap.dcMotor.get("left_front");
        front_right = hardwareMap.dcMotor.get("right_front");
        back_left = hardwareMap.dcMotor.get("left_back");
        back_right = hardwareMap.dcMotor.get("right_back");
        intake = hardwareMap.dcMotor.get("intake");
        assist = hardwareMap.dcMotor.get("assist");
        blocker = hardwareMap.servo.get("brake");
        launch = hardwareMap.dcMotor.get("launch");
        left_front_assist = hardwareMap.crservo.get("left_front_assist");
        right_front_assist = hardwareMap.crservo.get("right_front_assist");

        launch.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        intake.setDirection(DcMotor.Direction.REVERSE);
        front_left.setDirection(DcMotor.Direction.REVERSE);
        back_left.setDirection(DcMotor.Direction.REVERSE);
        front_right.setDirection(DcMotor.Direction.FORWARD);
        back_right.setDirection(DcMotor.Direction.FORWARD);
        multiplyer = 0.7;
    }

    @Override
    public void loop() {

        double drive  = -gamepad1.left_stick_y;
        double strafe =  gamepad1.left_stick_x;
        double twist  =  gamepad1.right_stick_x;

        double[] speeds = {
                (drive + strafe + twist),
                (drive - strafe - twist),
                (drive - strafe + twist),
                (drive + strafe - twist)
        };

        double max = Math.abs(speeds[0]);
        for (int i = 0; i < speeds.length; i++) {
            if ( max < Math.abs(speeds[i]) ) max = Math.abs(speeds[i]);
        }

        if (max > 1) {
            for (int i = 0; i < speeds.length; i++) speeds[i] /= max;
        }

        intake.setPower(gamepad2.right_stick_y);
        right_front_assist.setPower(-gamepad2.right_stick_y*0.8);
        left_front_assist.setPower(gamepad2.right_stick_y*0.8);
        assist.setPower(gamepad2.left_stick_y/2);

        if (gamepad2.right_trigger >= 0.5) {
            blocker.setPosition(0.8);
            launch.setPower(-0.9);

        } else if (gamepad2.left_trigger >= 0.5) {
            launch.setPower(0);
            blocker.setPosition(0.1);
        }

        if (gamepad1.right_trigger >= 0.5) {
            front_left.setPower(speeds[0]*1);
            front_right.setPower(speeds[1]*1);
            back_left.setPower(speeds[2]*1);
            back_right.setPower(speeds[3]*1);
        } else if (gamepad1.left_trigger >= 0.5){
            front_left.setPower(speeds[0]*0.2);
            front_right.setPower(speeds[1]*0.2);
            back_left.setPower(speeds[2]*0.2);
            back_right.setPower(speeds[3]*0.2);
        } else {
            front_left.setPower(speeds[0]*multiplyer);
            front_right.setPower(speeds[1]*multiplyer);
            back_left.setPower(speeds[2]*multiplyer);
            back_right.setPower(speeds[3]*multiplyer);
        }


        telemetry.addData("FL", speeds[0]);
        telemetry.addData("FR", speeds[1]);
        telemetry.addData("BL", speeds[2]);
        telemetry.addData("BR", speeds[3]);
        telemetry.update();

    }
}