package java_exam_1;

public class JavaExam1 {

    public static void main(String[] args) {

        //1
        int[] arr1 = {1, 4, 7, 8, 10};

        int sum1 = 0;

        for (int num : arr1) {
            if (num % 2 == 0) {
                sum1 += num;
            }
        }

        System.out.println("1) " + sum1);

        //2
        int[] arr2 = {4, 8, 2, 15, 1};

        int max2 = arr2[0];

        for (int num : arr2) {
            if (num > max2) {
                max2 = num;
            }
        }

        System.out.println("2) " + max2);

        //3
        String str3 = "hello";
        String reversed3 = "";

        for (int i = str3.length() - 1; i >= 0; i--) {
            reversed3 += str3.charAt(i);
        }

        System.out.println("3) " + reversed3);

        //4
        int[] arr4 = {1, 2, 3, 2, 5, 1};

        System.out.println("4) Duplicate numbers:");

        for (int i = 0; i < arr4.length; i++) {
            for (int j = i + 1; j < arr4.length; j++) {
                if (arr4[i] == arr4[j]) {
                    System.out.println(arr4[i]);
                }
            }
        }

        //5
        String str5 = "madam";
        String reversed5 = "";

        for (int i = str5.length() - 1; i >= 0; i--) {
            reversed5 += str5.charAt(i);
        }

        if (str5.equals(reversed5)) {
            System.out.println("5) Palindrome");
        } else {
            System.out.println("5) Not Palindrome");
        }

        //6
        String str6 = "Java is very easy";

        String[] words6 = str6.split(" ");

        System.out.println("6) " + words6.length);

        //7
        String str7 = "hello";

        System.out.println("7) Character frequency:");

        for (int i = 0; i < str7.length(); i++) {

            char ch = str7.charAt(i);
            int count7 = 0;

            for (int j = 0; j < str7.length(); j++) {
                if (ch == str7.charAt(j)) {
                    count7++;
                }
            }

            boolean alreadyPrinted = false;

            for (int k = 0; k < i; k++) {
                if (ch == str7.charAt(k)) {
                    alreadyPrinted = true;
                }
            }

            if (!alreadyPrinted) {
                System.out.println(ch + " -> " + count7);
            }
        }

        //8
        int[] arr8 = {5, 2, 4, 5, 1};

        int max8 = arr8[0];
        int count8 = 0;

        for (int num : arr8) {
            if (num > max8) {
                max8 = num;
            }
        }

        for (int num : arr8) {
            if (num == max8) {
                count8++;
            }
        }

        System.out.println("8) " + count8);

        //9
        int[] arr9 = {1, 2, 3, 5, 6};

        int total9 = 6 * 7 / 2;
        int sum9 = 0;

        for (int num : arr9) {
            sum9 += num;
        }

        System.out.println("9) " + (total9 - sum9));

        //10
        String str10 = "Java is very powerful language";
        String[] words10 = str10.split(" ");
        String longest10 = "";
        for (String word : words10) {
            if (word.length() > longest10.length()) {
                longest10 = word;
            }
        }
        System.out.println("10) " + longest10);
    }
}