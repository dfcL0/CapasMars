package frc.robot.Subsystems;
import com.ctre.phoenix6.hardware.TalonFX;
import frc.robot.Interfaces.ShooterIO;

public class Shooter implements ShooterIO{

    private TalonFX kraken;

    public Shooter(int canID) {
        this.kraken = new TalonFX(canID);
    }

    @Override
    public void moveWithVoltage(double voltage) {
        kraken.setVoltage(voltage);
    }

    @Override 
    public void setSpeed(double speed) {
        kraken.set(speed);
    }

    @Override 
    public void stopShooter() {
        kraken.stopMotor();
    }

    @Override
    public void reverseShooter() {
        kraken.set(-0.5); 
    }

    @Override
    public void updateInputs(ShooterInputs inputs) {
        inputs.currentSpeed = kraken.getVelocity().getValueAsDouble();
        inputs.motorTemperature = kraken.getDeviceTemp().getValueAsDouble();
        inputs.appliedVoltage = kraken.getMotorVoltage().getValueAsDouble();
        inputs.appliedCurrent = kraken.getSupplyCurrent().getValueAsDouble();
    }
}

