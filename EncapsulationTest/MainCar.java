package EncapsulationTest;

public class MainCar {
    public static void main(String[] args) {
        Car car = new Car ("BMW", "F10", 50000.0, 2022);
        car.printInfo();
        car.setPrice(58948.9);
        System.out.println("New Price: " + car.getPrice());
        car.applyDiscount(10);

    }
}
