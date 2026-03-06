package frc.robot.subsystems;
import edu.wpi.first.wpilibj.DigitalInput;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.IntakeAxisConstants;

public class IntakeAxisSubsystem extends SubsystemBase {
    private final SparkMax m_intakeAxis;
    // private final DigitalInput m_fLimitswitch = new DigitalInput(0);
    // private final DigitalInput m_rLimitSwitch = new DigitalInput(1);

    public IntakeAxisSubsystem(int kIntakeAxisCanId) {
        // m_intakeSet.setInverted(true); 
        m_intakeAxis = new SparkMax(kIntakeAxisCanId, MotorType.kBrushed);
        
    }

    public void setIntake(double speed) {
        m_intakeAxis.set(speed);
    }
}
