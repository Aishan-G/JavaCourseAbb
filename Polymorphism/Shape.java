package Polymorphism;

public abstract class Shape {
    String color;
    public Shape(String color) {
        this.color = color;
    }

    public double calculateArea(){
        return 0;
    };
    public void printShape() {
        System.out.println("Shape: " + color);
    };
    @Override
    public String toString() {
        return "Color: " + color;
    }


}
