package org.firstinspires.ftc.teamcode.drive;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name="Autonomous Mode Right", group="Linear OpMode")
public class AutonomousModeRight extends LinearOpMode {

    // Driving and Mechanism Motors
    private DcMotor frontLeft, frontRight, backLeft, backRight;
    private DcMotor intakeMotor, flywheelMotor,intakeMotorTwoElectricBogaloo;

    private ElapsedTime runtime = new ElapsedTime();

    // Exact driving math from TeleOp
    public void driveInDirection(double x, double y, double rx) {
        double fl = y + x + rx;
        double fr = y - x + rx;
        double bl = y - x - rx;
        double br = y + x - rx;

        double max = Math.max(1.0,
            Math.max(Math.abs(fl),
            Math.max(Math.abs(fr),
            Math.max(Math.abs(bl), Math.abs(br)))));

        frontLeft.setPower(fl / max); 
        frontRight.setPower(fr / max);
        backLeft.setPower(bl / max);
        backRight.setPower(br / max);
    }

    public void driveForward(double power)  { driveInDirection(0, power, 0); }
    public void driveBackward(double power) { driveInDirection(0, -power, 0); }
    public void strafeRight(double power)   { driveInDirection(power, 0, 0); }
    public void strafeLeft(double power)    { driveInDirection(-power, 0, 0); }
    public void turnRight(double power)     { driveInDirection(0, 0, power); }
    public void turnLeft(double power)      { driveInDirection(0, 0, -power); }
    public void stopDriving()               { driveInDirection(0, 0, 0); }

    @Override
    public void runOpMode() {
        frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
        frontRight = hardwareMap.get(DcMotor.class, "frontRight");
        backLeft = hardwareMap.get(DcMotor.class, "backLeft");
        backRight = hardwareMap.get(DcMotor.class, "backRight");
        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        flywheelMotor = hardwareMap.get(DcMotor.class, "flywheelMotor");
        intakeMotorTwoElectricBogaloo = hardwareMap.get(DcMotor.class, "intakeMotorTwoElectricBogaloo");
       
        frontLeft.setDirection(DcMotor.Direction.REVERSE);
        backLeft.setDirection(DcMotor.Direction.REVERSE);
       
        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        waitForStart();
        runtime.reset(); // Reset timer  when Start is pressed

        while (opModeIsActive()) {
            double timeInSeconds = runtime.seconds();

            if (timeInSeconds <= 2.0) {
                driveForward(1.0);
                telemetry.addData("Phase", "1 - Forward");
                intakeMotorTwoElectricBogaloo.setPower(1);
            } else if (timeInSeconds <= 3.0) {
                turnLeft(1.0);
               telemetry.addData("Phase", "2 - Turn Left");
            } else if (timeInSeconds <= 3.5) {
                driveForward(1.0);
                telemetry.addData("Phase", "3 - Forward");
                intakeMotorTwoElectricBogaloo.setPower(1);
            } else if (timeInSeconds <= 4.5) {
                turnLeft(1.0);
                telemetry.addData("Phase", "4 - Backward");
            } else if (timeInSeconds <= 5.5) {
                turnLeft(1.0);
                intakeMotorTwoElectricBogaloo.setPower(1);
                telemetry.addData("Phase", "5 - Turn Left");
            }else {
                stopDriving();
                telemetry.addData("Phase", "6 - Done");
            }

            telemetry.addData("Time", String.format("%.2f", timeInSeconds));
            telemetry.update();
        }
    }
}
