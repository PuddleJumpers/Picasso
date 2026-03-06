// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ShooterConstants;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

public class ShooterSubsystem extends SubsystemBase{

  private final SparkMax m_shooter;
  private final SparkMax m_shooterFunnel;

  public ShooterSubsystem(int kShooterCanId, int kShooterFunnelCanId){
    m_shooter = new SparkMax(kShooterCanId, MotorType.kBrushless);
    m_shooterFunnel = new SparkMax(kShooterFunnelCanId, MotorType.kBrushed);

  }

  public void setShooter(double speed){
    m_shooter.set(-speed);
    m_shooterFunnel.set(speed * 0.7);
  }
}
