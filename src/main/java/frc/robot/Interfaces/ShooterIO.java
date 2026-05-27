package frc.robot.Interfaces;
import com.stzteam.mars.models.singlemodule.Data;
import com.stzteam.mars.models.singlemodule.IO;

public interface ShooterIO extends IO<ShooterIO.ShooterInputs> {

    public static class ShooterInputs extends Data<ShooterInputs> { //creo mi ShooterInputs

        public double currentSpeed = 0.0;
        public double targetSpeed = 0.0;
        public double motorTemperature = 0.0; // celsius
        public boolean hasPiece = false; //checar si hay pieza
        public double appliedVoltage = 0.0; 
        public double appliedCurrent = 0.0;

    }

    public void moveWithVoltage(double voltage);
    public void setSpeed(double speed); 
    public void stopShooter();
    public void reverseShooter();

    
}
