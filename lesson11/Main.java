package lesson11;

public class Main {
    public static void main(String[] args) {
        MathOperation math = new MathOperation();

        int sum_result = math.sum.calculate(10, 11);
        int multiple_result = math.multiple.calculate(12, 2);

        System.out.println("Sum_result: " + sum_result);
        System.out.println("Multiple_result: " + multiple_result);

    }
}
