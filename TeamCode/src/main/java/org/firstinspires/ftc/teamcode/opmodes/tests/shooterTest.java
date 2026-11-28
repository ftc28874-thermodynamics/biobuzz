package org.firstinspires.ftc.teamcode.opmodes.tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.robot.Intake;
import org.firstinspires.ftc.teamcode.robot.Shooter;

@TeleOp(name = "Shooter Test TeleOp")
public class shooterTest extends LinearOpMode {

    public Intake intake;

    // Manual power control variables
    private double manualPower = 0.0;
    private static final double POWER_STEP = 0.05; // Changes power by 5% per trigger press

    // Tracks previous trigger states so holding a trigger only steps once per press
    private boolean lastRT = false;
    private boolean lastLT = false;

    @Override
    public void runOpMode() {
        intake = new Intake(hardwareMap);
        Shooter.init(hardwareMap);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            // 1. Check if triggers are pressed past halfway (0.5)
            boolean currentRT = gamepad1.right_trigger > 0.5;
            boolean currentLT = gamepad1.left_trigger > 0.5;

            // Increase power with RT (rising-edge detection)
            if (currentRT && !lastRT) {
                manualPower += POWER_STEP;
            }
            // Decrease power with LT (rising-edge detection)
            if (currentLT && !lastLT) {
                manualPower -= POWER_STEP;
            }

            lastRT = currentRT;
            lastLT = currentLT;

            // Keep power within valid motor limits (0.0 to 1.0, or change 0.0 to -1.0 to allow reverse)
            manualPower = Range.clip(manualPower, 0.0, 1.0);

            // 2. Emergency stop with B button
            if (gamepad1.b) {
                manualPower = 0.0;
            }

            // 3. Apply power and read RPM
            Shooter.setPower(manualPower);
            double currentRPM = Shooter.getCurrentRPM();

            // 4. Display live telemetry
            telemetry.addData("Set Power", "%.2f", manualPower);
            telemetry.addData("Current RPM", "%.1f", currentRPM);
            telemetry.addLine("RT: +5% Power | LT: -5% Power | B: Stop");
            telemetry.update();
        }
    }
}