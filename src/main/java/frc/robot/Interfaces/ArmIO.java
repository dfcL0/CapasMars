package frc.robot.Interfaces;
import com.stzteam.mars.models.singlemodule.Data;
import com.stzteam.mars.models.singlemodule.IO;

public interface ArmIO extends IO<ArmIO.ArmInputs> {

    public static class ArmInputs extends Data<ArmInputs> {

        public double currentAngle = 0.0; //degrees
        public double targetAngle = 0.0; //degrees
        public boolean bottomLimit = false; //booleano para indicar si el brazo ya alcanzó el límite inferior
        public boolean topLimit = false; 
        public double appliedVoltage = 0.0; 
        public double appliedCurrent = 0.0;

    }

    public void moveWithVoltage(double voltage); 
    public void setSpeed (double speed);
    public void moveToAngle(double angle);
    public void stopArm();
    public void resetEncoder(); //Calibra posición

    
}
