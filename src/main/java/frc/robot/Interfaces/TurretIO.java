package frc.robot.Interfaces;
import com.stzteam.mars.models.singlemodule.Data;
import com.stzteam.mars.models.singlemodule.IO;

public interface TurretIO extends IO<TurretIO.TurretInputs> {

    public static class TurretInputs extends Data<TurretInputs> {

        public double currentAngle = 0.0; // ángulo actual del turret
        public double targetAngle = 0.0; 
        public double rps = 0.0; //revoluciones por segundo del turret
        public double appliedVoltage = 0.0; //voltaje aplicado al turret
        public double appliedCurrent = 0.0; //corriente aplicada al turret
}

    public void moveWithVoltage(double voltage); //método para mover el turret con un voltaje específico
    public void setSpeed(double speed); //método para mover el turret con una velocidad específica (DutyCycle)              
    public void moveToAngle(double angle); 
    public void resetEncoder(); //método para reiniciar encoder de turret

}