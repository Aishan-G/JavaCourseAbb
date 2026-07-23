package lesson11;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        // 1
        MathOperation math = new MathOperation();

        int sum_result = math.sum.calculate(10, 11);
        int multiple_result = math.multiple.calculate(12, 2);

        System.out.println("Sum_result: " + sum_result);
        System.out.println("Multiple_result: " + multiple_result);

        System.out.println("---------------------------------------");
        // 2
        String[] cifs = {
                "1234567",
                "",
                null,
                "12A4567",
                "12345",
                "123456789"};

        List<Validator<String>> validators = CifCheck.getRules();

        for (String cif : cifs) {
            System.out.println("Checkled CIF: " + cif);

            validators.forEach(v -> {
                        if (!v.check(cif)) {
                            System.out.println("Wrong: " + v.getName());
                        }
                    }
            );
        }
    }
}
