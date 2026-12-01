package frc.robot.Autos;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.Arm.Arm;
import frc.robot.subsystems.Arm.ArmSim;
import frc.robot.subsystems.Drive.Drive;
import frc.robot.subsystems.Drive.DriveSim;

public final class Autos
{
    private final Drive m_drive;
    private final Arm m_arm;

    public Autos(Drive m_drive2, Arm m_arm2)
    {
        m_drive = m_drive2;
        m_arm = m_arm2;
    }

    public Command getAutonomousCommand()
    {
        return Commands.sequence(
            Commands.runOnce(() -> m_arm.setArmSpeed(.6), m_arm),
            Commands.waitSeconds(.75),
            Commands.runOnce(() -> m_arm.setArmSpeed(-.6), m_arm),
            Commands.waitSeconds(.75),
            Commands.runOnce(() -> m_arm.setArmSpeed(0), m_arm),
            Commands.race(
                Commands.run(() -> m_drive.tankDrive(1, -1), m_drive),
                Commands.waitSeconds(0.5)
            ),
            Commands.race(
                Commands.run(() -> m_drive.tankDrive(1, 1), m_drive),
                Commands.waitSeconds(5)
            ),
            Commands.race(
                Commands.run(() -> m_drive.tankDrive(-1, -1), m_drive),
                Commands.waitSeconds(0.1)
            ),
            Commands.race(
                Commands.run(() -> m_drive.tankDrive(1, -1), m_drive),
            Commands.waitSeconds(0.5)
            ),
            Commands.race(
                Commands.run(()->m_drive.tankDrive(1, 1), m_drive),
                Commands.waitSeconds(5)
            ),
            Commands.race(
                  Commands.run(() -> m_drive.tankDrive(0, 0), m_drive),
                Commands.waitSeconds(2)
            )
        );
    }

    public static Autos Autos(DriveSim m_drive2, ArmSim m_arm2) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'Autos'");
    }
}