package frc.robot.subsystems;

import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.IntakeConstants;
import com.revrobotics.spark.SparkLowLevel.MotorType;
 
public class IntakeSubsystem extends SubsystemBase {

    private final SparkMax m_intake;
   //  private final SparkClosedLoopController m_intakeClosedLoopController;


   public IntakeSubsystem(int kIntakeCanId){

      m_intake = new SparkMax(kIntakeCanId, MotorType.kBrushless);
      // m_intakeClosedLoopController = m_intake.getClosedLoopController();
   }

   public void setSpin(double spin){
      m_intake.set(spin);
      }
   }
 
   
