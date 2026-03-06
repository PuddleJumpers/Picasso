package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.IntakeAxisSubsystem;
import frc.robot.subsystems.IntakeSubsystem;

public class IntakeCmd extends Command{
      @SuppressWarnings("PMD.UnusedPrivateField")
    private final IntakeSubsystem intakeSubsystem;
    private final IntakeAxisSubsystem intakeAxisSubsystem;
    private final double speed;
    private final double spin;

    public IntakeCmd(IntakeSubsystem intakeSubsystem, IntakeAxisSubsystem intakeAxisSubsystem, double speed, double spin){
        this.speed = speed;
        this.spin = spin;
        this.intakeSubsystem = intakeSubsystem;
        this.intakeAxisSubsystem = intakeAxisSubsystem;
        addRequirements(intakeSubsystem, intakeAxisSubsystem);
        
    }

    @Override
    public void initialize(){

    }

    @Override
    public void execute(){
        intakeSubsystem.setSpin(spin);  
        intakeAxisSubsystem.setIntake(speed);
    }
    
     @Override
    public void end(boolean interrupted){

    }
    @Override
    public boolean isFinished(){
        return false;
    }
}
