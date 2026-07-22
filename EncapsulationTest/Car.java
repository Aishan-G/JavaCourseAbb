package EncapsulationTest;

public class Car {
    private String brand;
    private String model;
    private double price;
    private int year;

    public Car (String brand, String model, double price, int year) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.year = year;
    }
    public String getBrand() {
        return brand;
    }
    public String  getModel() {
        return model;
    }
    public double getPrice() {
        return price;
    }
    public int getYear(){
        return year;
    }
    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        }
    }
    public void setBrand(String brand){
        this.brand = brand;
    }
    public void setModel(String model){
        this.model = model;
    }
    public void setYear(int year){
        this.year = year;
    }

    public void printInfo(){
        System.out.println("Brand: " + getBrand());
        System.out.println("Model: " + getModel());
        System.out.println("Price: " + getPrice());
        System.out.println("Year: " + getYear());

    }
    public void applyDiscount(double percent){
        price = price - (price * percent/100);
        System.out.println("Discount applied: " + percent + " , Price: " + price);

    }
}

