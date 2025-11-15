package org.firstinspires.ftc.teamcode.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.mechanisms.AprilTagWebcam;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;

@Autonomous
public class AprilTagExample extends OpMode {
    public Servo cameraServo;

    AprilTagWebcam aprilTagWebcam = new AprilTagWebcam();
    int recognizer = 21;

    @Override
    public void init() {
        cameraServo = hardwareMap.get(Servo.class, "camera_servo");
        aprilTagWebcam.init(hardwareMap, telemetry);
        cameraServo.setPosition(0);
    }

    @Override
    public void loop() {
        aprilTagWebcam.update();
        AprilTagDetection idRecognizer = aprilTagWebcam.getTagBySpecificId(recognizer);
        aprilTagWebcam.displayDetectionTelemetry(idRecognizer);
        if (aprilTagWebcam.getDetectedTags().contains(recognizer)) {
            if (idRecognizer.ftcPose.yaw <= -2) {
                cameraServo.setPosition(cameraServo.getPosition() + 2);
            } else if (idRecognizer.ftcPose.yaw >= 2){
                cameraServo.setPosition(cameraServo.getPosition() - 2);
            }
        }
    }
}
