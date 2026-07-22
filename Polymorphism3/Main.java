package Polymorphism3;

public class Main {
    public static void main(String[] args) {

        Calculator calc = new Calculator();
        System.out.println(calc.add(1, 2));
        System.out.println(calc.add(2.3, 5.8));
        System.out.println(calc.add(1, 5,85));
        System.out.println(calc.add("Hello", "Java"));
        System.out.println(calc.multiply(8, 97));
        System.out.println(calc.multiply(4.58, 8.97));
    }
}
