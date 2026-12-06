
package org.firstinspires.ftc.teamcode;


//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp (name = "FTC Team Code")
public class FtcCode extends LinearOpMode {


    private DcMotor motorBackLeft;
    private DcMotor motorBackRight;
    private DcMotor motorFrontLeft;
    private DcMotor motorFrontRight;
    private Servo launchGate;
    private Servo flowerGate; // Or pollenGate?

    @Override
    public void runOpMode() throws InterruptedException {
        motorBackLeft = hardwareMap.get(DcMotor.class, "motorBackLeft");
        motorBackRight = hardwareMap.get(DcMotor.class, "motorBackRight");
        motorFrontLeft = hardwareMap.get(DcMotor.class, "motorFrontLeft");
        motorFrontRight = hardwareMap.get(DcMotor.class, "motorFrontRight");


        motorFrontRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        motorFrontLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        motorBackRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        motorBackLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        motorFrontRight.setDirection(DcMotorSimple.Direction.REVERSE);
        motorBackRight.setDirection(DcMotorSimple.Direction.REVERSE);


        telemetry.addLine("Hello World");
        telemetry.update();


        waitForStart();


        while (opModeIsActive()) {
            // If the left bumper is pressed, set the power to -0.3, else, set it to 0.3.
            double power = gamepad1.left_bumper ? -0.3 : 0.3;


            // If the gamepad1 a,b,x,y are pressed, set the power to the variable power, else, set it to 0.
            motorBackLeft.setPower(gamepad1.a ? power : 0);
            motorBackRight.setPower(gamepad1.b ? power : 0);
            motorFrontLeft.setPower(gamepad1.x ? power : 0);
            motorFrontRight.setPower(gamepad1.y ? power : 0);


            telemetry.addData("A -> motorBackLeft", motorBackLeft.getPower());
            telemetry.addData("B -> motorBackRight", motorBackRight.getPower());
            telemetry.addData("X -> motorFrontLeft", motorFrontLeft.getPower());
            telemetry.addData("Y -> motorFrontRight", motorFrontRight.getPower());


            double y = gamepad1.left_stick_y;       // Forward / Backward (-1.0 to 1.0)
            double x = gamepad1.left_stick_x * 0.9; // Strafe Left / Right (scaled to 90% speed)
            double rx = -gamepad1.right_stick_x;    // Rotate / Spin Left / Right (inverted)


            // Math max returns the greater value with 1.7 being the safety net
            double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1.7);
            // abs returns the absolute value to avoid negative values

//            y = 0.5 (forward) (going 45 degrees to the right if oriented in such a way)
//            x = 0.5 (right?) (going )
//            rx = 1 (left?)
//            front left goes at 2/2 = 1
//            backLeftPower goes at 1/2 = 0.5
//            frontRightPower goes at -1/2 = -0.5
//            backRightPower goes at 0/2 = 0

            double frontLeftPower = (y + x + rx) / denominator;
            double backLeftPower = (y - x + rx) / denominator;
            double frontRightPower = (y - x - rx) / denominator;
            double backRightPower = (y + x - rx) / denominator;


            // Temporary code
            double rightTrigger = gamepad1.right_trigger;
            double leftTrigger = gamepad1.left_trigger;
            boolean rightBumper = gamepad1.right_bumper;
            boolean leftBumper = gamepad1.left_bumper;


            boolean speedDecrease = leftTrigger > 0;
            boolean speedIncrease = rightTrigger > 0;




//            motorFrontLeft.setPower(frontLeftPower);
//            motorBackLeft.setPower(backLeftPower);
//            motorFrontRight.setPower(frontRightPower);
//            motorBackRight.setPower(backRightPower);


            telemetry.addData("Right Trigger", rightTrigger);
            telemetry.addData("Left Trigger", leftTrigger);
            telemetry.addData("Speed Decrease", speedDecrease);
            telemetry.addData("Speed Increase", speedIncrease);
            telemetry.addData("Right Bumper", rightBumper);
            telemetry.addData("Left Bumper", leftBumper);
            telemetry.addData("Original power value:", frontLeftPower);
            // telemetry.addData("Updated value with right trigger slowed:", frontLeftPower * rightTrigger/10);
            telemetry.update();
        }
    }
}
