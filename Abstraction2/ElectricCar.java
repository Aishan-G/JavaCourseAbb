package Abstraction2;
public class ElectricCar extends Car implements Chargeable {
    private int batteryLevel;

    public ElectricCar(String brand, int speed, int doors, int batteryLevel) {
        super(brand, speed, doors);
        this.batteryLevel = batteryLevel;
    }

    @Override
    public void charge() {
        batteryLevel = 100;
        System.out.println("Batareya dolduruldu: " + batteryLevel + "%");
    }

    @Override
    public String getBattery() {
        return batteryLevel + "%";
    }
}