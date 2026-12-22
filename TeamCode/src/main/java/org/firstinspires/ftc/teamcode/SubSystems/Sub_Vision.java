package org.firstinspires.ftc.teamcode.SubSystems;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.Size;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.internal.camera.calibration.CameraCalibration;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.VisionProcessor;
import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.MatOfPoint;
import org.opencv.core.MatOfPoint2f;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;
import org.opencv.imgproc.Imgproc;

import java.util.ArrayList;
import java.util.List;

public class Sub_Vision implements VisionProcessor {
    private final Mat hsvImage = new Mat();
    private final Mat purpleMask = new Mat();
    private final Mat cleaner = Imgproc.getStructuringElement(
            Imgproc.MORPH_RECT,
            new org.opencv.core.Size(3, 3)
    );

    private final List<MatOfPoint> detectedShapes = new ArrayList<>();
    private final List<Rect> detectedBoxes = new ArrayList<>();

    private volatile Point largestCenter;

    private final Paint boxPaint = new Paint();
    private final Paint textPaint = new Paint();

    public Sub_Vision() {
        boxPaint.setColor(Color.MAGENTA);
        boxPaint.setStyle(Paint.Style.STROKE);
        boxPaint.setStrokeWidth(3);

        textPaint.setColor(Color.WHITE);
        textPaint.setTextSize(24);
    }

    @Override
    public void init(int width, int height, CameraCalibration calibration) {}

    @Override
    public Object processFrame(Mat frame, long captureTimeNanos) {
        //set the points
        MatOfPoint2f screenPoints = new MatOfPoint2f(
                new Point(123, 111),
                new Point(555, 116),
                new Point(482, 46),
                new Point(164, 38)
        );

        MatOfPoint2f destinationPoints = new MatOfPoint2f(
                new Point(123, 462),
                new Point(555, 462),
                new Point(555, 30),
                new Point(123, 30)//432
        );

        Mat warpingMatrix = Imgproc.getPerspectiveTransform(screenPoints, destinationPoints);

        Imgproc.warpPerspective(
                frame,
                frame,
                warpingMatrix,
                new org.opencv.core.Size(640*2, 480*2)
        );

        Imgproc.cvtColor(frame, hsvImage, Imgproc.COLOR_RGB2HSV);

        Core.inRange(hsvImage, new Scalar(125, 100, 50),
                new Scalar(155, 255, 255), purpleMask);

        Imgproc.morphologyEx(purpleMask, purpleMask, Imgproc.MORPH_OPEN, cleaner);
        Imgproc.morphologyEx(purpleMask, purpleMask, Imgproc.MORPH_CLOSE, cleaner);

        for (MatOfPoint contour : detectedShapes) {
            contour.release();
        }

        detectedShapes.clear();
        detectedBoxes.clear();
        largestCenter = null;

        Imgproc.findContours(
                purpleMask, detectedShapes, new Mat(),
                Imgproc.RETR_EXTERNAL, Imgproc.CHAIN_APPROX_TC89_KCOS
        );

        double largestArea = 100;
        double smallestArea = 50;

        for (MatOfPoint contour : detectedShapes) {
            double area = Imgproc.contourArea(contour);

            if (area > smallestArea && area < largestArea) {
                continue;
            }

            Rect box = Imgproc.boundingRect(contour);
            detectedBoxes.add(box);

            if (area > largestArea) {
                largestArea = area;
                largestCenter = new Point(
                        box.x + box.width / 2.0,
                        box.y + box.height / 2.0
                );
            }
        }

        return null;
    }

    @Override
    public void onDrawFrame(
            Canvas canvas,
            int onscreenWidth,
            int onscreenHeight,
            float scaleBmpPxToCanvasPx,
            float scaleCanvasDensity,
            Object userContext
    ) {
        float scaleX = onscreenWidth / 640.0f;
        float scaleY = onscreenHeight / 480.0f;

        synchronized (detectedBoxes) {
            for (Rect box : detectedBoxes) {
                canvas.drawRect(
                        box.x * scaleX,
                        box.y * scaleY,
                        (box.x + box.width) * scaleX,
                        (box.y + box.height) * scaleY,
                        boxPaint
                );
            }
        }

        Point center = largestCenter;

        if (center != null) {
            canvas.drawText(
                    "TARGET DETECTED",
                    (float) center.x * scaleX,
                    (float) center.y * scaleY,
                    textPaint
            );
        }
    }

    public Point getLargestCenter() {
        Point center = largestCenter;
        return center == null ? null : new Point(center.x, center.y);
    }

    public VisionPortal getVisionPortal(HardwareMap hardwareMap) {
        return new VisionPortal.Builder()
                .setCamera(hardwareMap.get(WebcamName.class, "webcam"))
                .setCameraResolution(new Size(640, 480))
                .addProcessor(this)
                .build();
    }
}