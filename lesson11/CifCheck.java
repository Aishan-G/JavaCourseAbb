package lesson11;

import java.util.List;

public class CifCheck {

    public static List<Validator<String>> getRules() {

        Validator<String> isNotEmpty = new Validator<>(
                "CIF bos və ya null olmamalidir",
                cif -> cif != null && !cif.trim().isEmpty()
        );

        Validator<String> isLetter = new Validator<>(
                "CIF-de yalniz reqem olmalidir",
                cif -> cif != null && cif.matches("[0-9]+")
        );

        Validator<String> lengthRule = new Validator<>(
                "CIF tam olaraq 7 reqemden ibaret olmalidir",
                cif -> cif != null && cif.length() == 7
        );

        return List.of(
                isNotEmpty,
                isLetter,
                lengthRule
        );
    }
}
