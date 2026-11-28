package org.firstinspires.ftc.teamcode.opmodes.tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.robot.Intake;

@TeleOp(name = "Intake TeleOp")
public class intakeTest extends LinearOpMode {

    public Intake intake;

    @Override
    public void runOpMode() {
        // If your helper class has an init() method to map hardware, call it here:
        // Intake.init(hardwareMap);

        intake = new Intake(hardwareMap);
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.a) {
                intake.runIntake(1.0);
            } else {
                intake.stopIntake();
            }

            telemetry.update();
        }
    }
}