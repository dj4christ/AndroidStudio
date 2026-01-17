package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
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

    @Override
    public void init() {

        front_left   = hardwareMap.get(DcMotor.class, "left_front");
        front_right  = hardwareMap.get(DcMotor.class, "right_front");
        back_left    = hardwareMap.get(DcMotor.class, "left_back");
        back_right   = hardwareMap.get(DcMotor.class, "right_back");
        intake = hardwareMap.dcMotor.get("intake");
        assist = hardwareMap.dcMotor.get("assist");
        blocker = hardwareMap.servo.get("brake");
        launch = hardwareMap.dcMotor.get("launch");

        intake.setDirection(DcMotor.Direction.REVERSE);
        front_left.setDirection(DcMotor.Direction.REVERSE);
        back_left.setDirection(DcMotor.Direction.REVERSE);
        front_right.setDirection(DcMotor.Direction.FORWARD);
        back_right.setDirection(DcMotor.Direction.FORWARD);
        multiplyer = 0.4;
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
        assist.setPower(gamepad2.left_stick_y);

        if (gamepad2.right_trigger >= 0.5) {
            blocker.setPosition(0.8);
            launch.setPower(-0.8);
        } else if (gamepad2.left_trigger >= 0.5) {
            launch.setPower(0);
            blocker.setPosition(0);
        }

        front_left.setPower(speeds[0]*multiplyer);
        front_right.setPower(speeds[1]*multiplyer);
        back_left.setPower(speeds[2]*multiplyer);
        back_right.setPower(speeds[3]*multiplyer);

        telemetry.addData("FL", speeds[0]);
        telemetry.addData("FR", speeds[1]);
        telemetry.addData("BL", speeds[2]);
        telemetry.addData("BR", speeds[3]);
        telemetry.update();

    }
}