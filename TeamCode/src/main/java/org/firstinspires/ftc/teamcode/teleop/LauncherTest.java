package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.I2cDeviceSynch;
import com.qualcomm.robotcore.hardware.I2cAddr;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "LauncherTest", group = "Linear OpMode")
public class LauncherTest extends LinearOpMode {
    @Override
    public void runOpMode() {
        // Initialize the hardware
        // The strings here must correspond to the names of the motors in your robot config
        DcMotor leftFrontDrive = hardwareMap.dcMotor.get("left_front");
        double mod;
        mod = 0.5;

        leftFrontDrive.setDirection(DcMotor.Direction.REVERSE);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {


            double axial = -gamepad1.left_stick_y;

            leftFrontDrive.setPower(axial*mod);

            telemetry.update();

        }
    }
}
