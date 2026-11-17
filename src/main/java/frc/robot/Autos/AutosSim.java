package frc.robot.Autos;

import org.littletonrobotics.junction.Logger;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.Arm.ArmSim;
import frc.robot.subsystems.Drive.DriveSim;

public class AutosSim {

    private static final double kArmSpeed = 1.0;
    private static final double kArmSeconds = 1.0;
    private static final double kDriveSpeed = 0.5;
    private static final double kDriveSeconds = 3.0;

    private final DriveSim m_drive;
    private final ArmSim m_arm;

    public AutosSim(DriveSim drive, ArmSim arm) {
        m_drive = drive;
        m_arm = arm;
    }

    /** Schedule this from autonomousInit(); never call it from periodic. */
    public Command getAutonomousCommand() {
        return Commands.sequence(
                        Commands.runOnce(() -> Logger.recordOutput("Autos/Autonomous", true)),
                        Commands.run(() -> m_arm.setArmSpeed(kArmSpeed), m_arm)
                                .withTimeout(kArmSeconds),
                        Commands.runOnce(() -> m_arm.setArmSpeed(0.0), m_arm),
                        Commands.run(() -> m_drive.arcadeDrive(kDriveSpeed, 0.0), m_drive)
                                .withTimeout(kDriveSeconds),
                        Commands.runOnce(() -> m_drive.arcadeDrive(0.0, 0.0), m_drive),
                        Commands.runOnce(() -> Logger.recordOutput("Autos/Autonomous", false)))
                .withName("AutosSim/Autonomous")
                // Safety net: whatever happens, never leave an output enabled.
                .finallyDo(
                        () -> {
                            m_arm.setArmSpeed(0.0);
                            m_drive.arcadeDrive(0.0, 0.0);
                            Logger.recordOutput("Autos/Autonomous", false);
                        });
    }
}