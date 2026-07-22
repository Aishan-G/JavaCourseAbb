package Abstraction2;

import Abstraction2.Car;
import Abstraction2.ElectricCar;
import Abstraction2.MotorCycle;

public class Main {
    public static void main(String[] args) {
        Car car = new Car("BMW", 120, 4);
        MotorCycle moto = new MotorCycle("Honda", 90, false);
        ElectricCar ec = new ElectricCar("Tesla", 150, 4, 45);

        // getType() - polymorphism
        System.out.println(car.getType() + " | Marka: " + car.getBrand());
        System.out.println(moto.getType() + " | Marka: " + moto.getBrand());
        System.out.println(ec.getType() + " | Marka: " + ec.getBrand());

        System.out.println("---");
        System.out.println("Charge öncə: " + ec.getBattery());
        ec.charge();
        System.out.println("Charge sonra: " + ec.getBattery());

    }
}