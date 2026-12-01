package frc.robot.Autos;

import org.littletonrobotics.junction.Logger;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.Arm.ArmSim;
import frc.robot.subsystems.Drive.DriveSim;

public class AutosSim {

    private final DriveSim m_drive;
    private final ArmSim m_arm;

    public AutosSim(DriveSim drive, ArmSim arm) {
        m_drive = drive;
        m_arm = arm;
    }

    /** Set the arm speed, then hold it for the given time. */
    private Command arm(double speed, double seconds) {
        return Commands.sequence(
                Commands.runOnce(() -> m_arm.setArmSpeed(speed), m_arm),
                Commands.waitSeconds(seconds));
    }

    /** Set the tank drive outputs, then hold them for the given time. */
    private Command drive(double left, double right, double seconds) {
        return Commands.sequence(
                Commands.runOnce(() -> m_drive.tankDrive(left, right), m_drive),
                Commands.waitSeconds(seconds));
    }

    /** Schedule this from autonomousInit(); never call it from periodic. */
    public Command getAutonomousCommand() {
        return Commands.sequence(
                        Commands.runOnce(() -> Logger.recordOutput("Autos/Autonomous", true)),

                        arm(1, 2),
                        arm(-1, 2),
                        arm(0, 0),

                        drive(9, -9, 0.25),
                        drive(9, 9, 5),
                        drive(-1, -1, 0.1),
                        drive(9, -9, 0.25),
                        drive(9, 9, 5),
                        drive(0, 0, 2),
                        drive(-9, -9, 5),
                        drive(9, -9, 0.25),
                        drive(9, 9, 5),
                        drive(9, -9, 0.25),
                        drive(1, 1, 0.25),
                        drive(0, 0, 5),

                        arm(1, 2),
                        arm(-1, 2),

                        Commands.runOnce(() -> Logger.recordOutput("Autos/Autonomous", false)))
                .withName("AutosSim/Autonomous")
                // Safety net: whatever happens, never leave an output enabled.
                .finallyDo(
                        () -> {
                            m_arm.setArmSpeed(0.0);
                            m_drive.tankDrive(0.0, 0.0);
                            Logger.recordOutput("Autos/Autonomous", false);
                        });
    }
}