

package org.firstinspires.ftc.teamcode.opmodes.tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;



@TeleOp(name="ElonMain")

public class ElonMain extends LinearOpMode {

    // Declare OpMode members for each of the 4 motors.
    private ElapsedTime runtime = new ElapsedTime();
    private DcMotor driveFL = null;
    private DcMotor driveBL = null;
    private DcMotor driveFR = null;
    private DcMotor driveBR = null;
    private DcMotor intake;
    private DcMotor shooterD;
    private DcMotor shooterU;
    private Servo stopper;
    private Servo flower;


    @Override
    public void runOpMode() {

        // Initialize the hardware variables. Note that the strings used here must correspond
        // to the names assigned during the robot configuration step on the DS or RC devices.
        driveFL = hardwareMap.get(DcMotor.class, "driveFL");
        driveBL = hardwareMap.get(DcMotor.class, "driveBL");
        driveFR = hardwareMap.get(DcMotor.class, "driveFR");
        driveBR = hardwareMap.get(DcMotor.class, "driveBR");
        intake = hardwareMap.get(DcMotor.class, "intake");
        shooterD = hardwareMap.get(DcMotor.class, "ShooterD");
        shooterU = hardwareMap.get(DcMotor.class, "ShooterU");
        stopper = hardwareMap.get(Servo.class, "stopper");
        flower = hardwareMap.get(Servo.class, "flower");

        driveFL.setDirection(DcMotor.Direction.REVERSE);
        driveBL.setDirection(DcMotor.Direction.REVERSE);
        driveFR.setDirection(DcMotor.Direction.FORWARD);
        driveBR.setDirection(DcMotor.Direction.FORWARD);

        // Wait for the game to start (driver presses START)
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();
        runtime.reset();

        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {
            double max;

            // POV Mode uses left joystick to go forward & strafe, and right joystick to rotate.
            double axial   = -gamepad1.left_stick_y;  // Note: pushing stick forward gives negative value
            double lateral =  gamepad1.left_stick_x;
            double yaw     =  gamepad1.right_stick_x;

            // Combine the joystick requests for each axis-motion to determine each wheel's power.
            // Set up a variable for each drive wheel to save the power level for telemetry.
            double frontLeftPower  = axial + lateral + yaw;
            double frontRightPower = axial - lateral - yaw;
            double backLeftPower   = axial - lateral + yaw;
            double backRightPower  = axial + lateral - yaw;

            // Normalize the values so no wheel power exceeds 100%
            // This ensures that the robot maintains the desired motion.
            max = Math.max(Math.abs(frontLeftPower), Math.abs(frontRightPower));
            max = Math.max(max, Math.abs(backLeftPower));
            max = Math.max(max, Math.abs(backRightPower));

            if (max > 1.0) {
                frontLeftPower  /= max;
                frontRightPower /= max;
                backLeftPower   /= max;
                backRightPower  /= max;
            }

            // Send calculated power to wheels
            driveFL.setPower(frontLeftPower);
            driveFR.setPower(frontRightPower);
            driveBL.setPower(backLeftPower);
            driveBR.setPower(backRightPower);

            if (gamepad1.right_bumper) {
                ;
                intake.setPower(-1);
            } else {
                intake.setPower(0);
            }
            if (gamepad1.left_bumper) {
                ;
                intake.setPower(1);
            } else {
                intake.setPower(0);
            }
            if (gamepad1.dpad_up) {
                ;
                shooterU.setPower(-1);
                shooterD.setPower(1);
            } else {
                shooterU.setPower(0);
                shooterD.setPower(0);
            }
            if (gamepad1.b) {
                ;
                stopper.setPosition(0);
            } else {
                stopper.setPosition(0.3);
            }
        }
    }
}
