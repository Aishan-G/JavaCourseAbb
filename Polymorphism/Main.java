package Polymorphism;

public class Main {
    public static void main(String[] args) {
        Shape [] shapes = new Shape[3];
        shapes[0]= new Circle("green", 15.0);
        shapes[1]= new Rectangle("blue", 17.2, 25.0);
        shapes[2]= new Triangle("red", 8.0, 15.0);

        double max = 0;

        for(Shape s : shapes){
            System.out.println(s.calculateArea());

            if (s.calculateArea() > max){
                max = s.calculateArea();
            }
        }
        System.out.println("Max area: " + max);

    }
}
