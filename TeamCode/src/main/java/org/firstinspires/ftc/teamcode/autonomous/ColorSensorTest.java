package org.firstinspires.ftc.teamcode.autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.opencv.core.Mat;
import org.openftc.easyopencv.*;

@Autonomous(name="Color Sensor Test", group="Concept")
public class ColorSensorTest extends LinearOpMode
{
    double rp = 250;
    double gp = 140;
    double bp = 90;

    double rg = 99;
    double gg = 185;
    double bg = 118;

    double threshold = 50;

    String ball = "None";
    OpenCvCamera camera;
    ColorPipeline colorPipeline;

    @Override
    public void runOpMode()
    {
        int cameraMonitorViewId = hardwareMap.appContext.getResources().getIdentifier(
                "cameraMonitorViewId", "id", hardwareMap.appContext.getPackageName());
        camera = OpenCvCameraFactory.getInstance().createWebcam(
                hardwareMap.get(WebcamName.class, "Webcam 1"), cameraMonitorViewId
        );

        colorPipeline = new ColorPipeline();
        camera.setPipeline(colorPipeline);

        camera.openCameraDeviceAsync(new OpenCvCamera.AsyncCameraOpenListener()
        {
            @Override
            public void onOpened()
            {
                camera.startStreaming(800, 448, OpenCvCameraRotation.UPRIGHT);
                telemetry.addLine("Camera initialized");
                telemetry.update();
            }

            @Override
            public void onError(int errorCode)
            {
                telemetry.addData("Camera error", errorCode);
                telemetry.update();
            }
        });

        telemetry.setMsTransmissionInterval(50);

        waitForStart();

        while (opModeIsActive())
        {
            if ((colorPipeline.red >= rp-threshold && colorPipeline.red <= rp+threshold) && (colorPipeline.green >= gp-threshold && colorPipeline.green <= gp+threshold) && (colorPipeline.blue >= bp-threshold && colorPipeline.blue <= bp+threshold)){
                ball = "Purple";
            } else if ((colorPipeline.red >= rg-threshold && colorPipeline.red <= rg+threshold) && (colorPipeline.green >= gg-threshold && colorPipeline.green <= gg+threshold) && (colorPipeline.blue >= bg-threshold && colorPipeline.blue <= bg+threshold)) {
                ball = "Green";
            } else {
                ball = "None";
            }

            telemetry.addData("Red", colorPipeline.red);
            telemetry.addData("Green", colorPipeline.green);
            telemetry.addData("Blue", colorPipeline.blue);
            telemetry.addData("Ball: ", ball);
            telemetry.update();

            sleep(20);
        }
    }

    // ================= Color Pipeline ================= //
    static class ColorPipeline extends OpenCvPipeline
    {
        public int red = 0, green = 0, blue = 0;

        @Override
        public Mat processFrame(Mat input)
        {
            // Get image center
            int x = input.cols() / 2;
            int y = input.rows() / 2;

            // Read pixel (BGR format in OpenCV)
            double[] color = input.get(y, x);

            if (color != null) {
                red = (int) color[0];
                green = (int) color[1];
                blue = (int) color[2];
            }

            return input;
        }
    }
}
