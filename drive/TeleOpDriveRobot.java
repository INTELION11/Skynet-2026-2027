/*Copyright 2024, 2026 FIRST Tech Challenge Team 21881 and Contributors
BioBuzz Season (2026-2027)
    Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
associated documentation files (the "Software"), to deal in the Software without restriction,
including without limitation the rights to use, copy, modify, merge, publish, distribute,
sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:
    The above copyright notice and this permission notice shall be included in all copies or substantial
portions of the Software.
    THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT
NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.*/
//*IMPORTING HARDWARE
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode; //REMOVE THE 23!!!
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

//!SETUP
@TeleOp(name="TeleOp Drive Test", group= "Linear OpMode")
public class TeleOpDrive extends LinearOpMode {
private ElapsedTime runtime = new ElapsedTime();
//*DRIVING MOTORS
    DcMotor frontLeft, frontRight, backLeft, backRight, intakeMotor, intakeMotorTwoElectricBogaloo, flywheelMotor;
                        //IntakeThreeReturnOfTheJedii upgrade soon
//*DRIVING MATH Thingy
    public void driveInDirection(double x, double y, double rx){
        double fl = y + x + rx;// double fl = y + x + rx;
        double fr = y - x + rx;// double fr = y - x - rx;
        double bl = y - x - rx;//double bl = y - x + rx;
        double br = y + x - rx;//double br = y + x - rx;
        // Normalize so no value exceeds 1
        double max = Math.max(Math.abs(fl), Math.max(Math.abs(fr),
                    Math.max(Math.abs(bl), Math.abs(br))));
        if (max > 1.0) {
            fl /= max;
            fr /= max;
            bl /= max;
            br /= max;
        }
        frontLeft.setPower(fl); 
        frontRight.setPower(fr);
        backLeft.setPower(bl);
        backRight.setPower(br);
    }
    public void driveForward(double power)  { driveInDirection(0, power, 0); }
    public void driveBackward(double power) { driveInDirection(0, -power, 0); }
    public void strafeRight(double power)   { driveInDirection(power, 0, 0); }
    public void strafeLeft(double power)    { driveInDirection(-power, 0, 0); }
    public void turnRight(double power)     { driveInDirection(0, 0, power); }
    public void turnLeft(double power)      { driveInDirection(0, 0, -power); }
    public void stopDriving()               { driveInDirection(0, 0, 0); }
//!INITIALIZE
    @Override
    public void runOpMode() { // when initialized button is pressed
        frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
        frontRight = hardwareMap.get(DcMotor.class, "frontRight");// connecting hardware with variables
        backLeft = hardwareMap.get(DcMotor.class, "backLeft");
        backRight = hardwareMap.get(DcMotor.class, "backRight");
        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        flywheelMotor = hardwareMap.get(DcMotor.class, "flywheelMotor");
        intakeMotorTwoElectricBogaloo = hardwareMap.get(DcMotor.class, "intakeMotorTwoElectricBogaloo");
//*CORRECTING MOTORS AND DRIVING STOP
        frontLeft.setDirection(DcMotor.Direction.REVERSE);// correcting motors that are spinning wrong direction
        backLeft.setDirection(DcMotor.Direction.REVERSE);

        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);// if motors are zero, then stop moving
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        waitForStart();// when button start is pressed
        runtime.reset();
//!MAIN LOOP
        boolean EasterEgg = false;
        while (opModeIsActive()) {
            double timeInSeconds = runtime.seconds();
            double yl1 = Math.abs(gamepad1.left_stick_x) > 0.05 ? gamepad1.left_stick_x : 0; // Forward/Backward
            double xl1 = Math.abs(gamepad1.left_stick_y) > 0.05 ? gamepad1.left_stick_y : 0;  // Strafe Left/Right
            double yr1 = Math.abs(gamepad1.right_stick_y) > 0.05 ? gamepad1.right_stick_y : 0;
            
            if (gamepad1.b == true) {
                driveInDirection(-xl1/2, yl1/2, yr1/2);
            } else if (gamepad1.a == true){
                driveInDirection(xl1/4, yl1/4, yr1/4);
            }else {
                driveInDirection(-xl1, yl1, yr1);
            }
//*INTAKE CONTROL LOGIC
            if (gamepad2.right_bumper == true) {
                intakeMotor.setPower(1);
                intakeMotorTwoElectricBogaloo.setPower(-1);
            } else if (gamepad2.left_bumper == true) {
                intakeMotor.setPower(-1);
                intakeMotorTwoElectricBogaloo.setPower(1);
            } else if (gamepad2.right_stick_button) {
                intakeMotor.setPower(1);
                intakeMotorTwoElectricBogaloo.setPower(-1);
            } else {
                intakeMotor.setPower(0.0);
                intakeMotorTwoElectricBogaloo.setPower(0);
            }
//*FLYWHEEL SMT LOGIC
            if (gamepad2.right_trigger > 0.1) {
                flywheelMotor.setPower(0.0);
                flywheelMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            }else{
                
                flywheelMotor.setPower(-0.72);
                
            }

//*Easster Egg 
            if (gamepad1.x == true){
                EasterEgg = true;
                if (timeInSeconds <= 1.0){
                    turnRight(1.0);
                    driveForward(1);
                } else if (timeInSeconds <= 2.0){
                    turnLeft(1.0);
                    driveBackward(1);
                } else if (timeInSeconds <= 2.2){
                    turnRight(1.0);
                } else if (timeInSeconds <= 2.4){
                    turnLeft(1.0);
                } else if (timeInSeconds <= 2.6){
                    turnRight(1.0);
                } else if (timeInSeconds <= 2.8){
                    flywheelMotor.setPower(1.0);
                    intakeMotor.setPower(-1);
                    intakeMotorTwoElectricBogaloo.setPower(1);
                } else if (timeInSeconds <= 2.9){
                    flywheelMotor.setPower(0.0);
                    intakeMotor.setPower(1);
                    intakeMotorTwoElectricBogaloo.setPower(-1);
                } else if (timeInSeconds <= 3.1){
                    flywheelMotor.setPower(-1.0);
                } else {
                    stopDriving();
                }
            }
//*TELEMETRY DATA            telemetry.addData("Joystick Y (Forward)", yl1);
            telemetry.addData("Joystick X (Strafe)", xl1);
            telemetry.addData("Joystick RX (Rotate)", yr1);
            telemetry.addData("Intake/Outake",intakeMotor.getPower() );
            telemetry.addData("intakeMotorTwoElectricBogaloo", intakeMotorTwoElectricBogaloo.getPower());
            telemetry.addData("flyWheel",flywheelMotor.getPower());
            telemetry.addData("Easter Egg",EasterEgg);
            telemetry.update();
        }
    }
}