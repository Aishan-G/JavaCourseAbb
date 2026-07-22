package Abstraction2;

public class MotorCycle extends Vehicle {
    boolean hasSideCar;

    public MotorCycle(String brand, int speed, boolean hasSideCar) {
        super(brand, speed);
        this.hasSideCar = hasSideCar;
    }

    public boolean getHasSideCar() {
        return hasSideCar;
    }

    public void setHasSideCar(boolean hasSideCar) {
        this.hasSideCar = hasSideCar;
    }

    @Override
    public String getType() {
        return "Motorsiklet";
    }
}
