package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.IntakeAxisSubsystem;
import frc.robot.subsystems.IntakeSubsystem;

public class IntakeAxisCmd extends Command {
    private final IntakeAxisSubsystem intakeAxisSubsystem;
    private final double speed;

    public IntakeAxisCmd(IntakeAxisSubsystem intakeAxisSubsystem, double speed){
        this.speed = speed;
        this.intakeAxisSubsystem = intakeAxisSubsystem;
        addRequirements(intakeAxisSubsystem);
    }

    @Override
    public void initialize(){

    }

    @Override
    public void execute(){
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