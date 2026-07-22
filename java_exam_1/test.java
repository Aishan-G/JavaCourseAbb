package java_exam_1;

import java.util.Arrays;

public class test {
    public static void main(String[] args) {

        //1
        int[] arr1 = {1, 4, 7, 8, 10};
        int sum1 = 0;

        for (int num : arr1) {
            if (num % 2 == 0) {
                sum1 += num;
            }
        }
        System.out.println("1. " + sum1);

        //2
        int[] arr2 = {4, 8, 2, 15, 1};
        int max2 = arr2[0];

        for (int num2 : arr2) {
            if (num2 > max2) {
                max2 = num2;
            }
        }
        System.out.println("2. " + max2);

        //3
        String str3 = "hello";
        String reversed3 = "";
        //4
        for (int i = str3.length() - 1; i >= 0; i--) {
            reversed3 += str3.charAt(i); // 4- o
            // 3-ol
            //2-oll
            //....
        }
        System.out.println("3. " + reversed3);

        //4
        int[] arr4 = {1, 2, 3, 2, 5, 1,};
        for (int i = 0; i < arr4.length; i++) {
            for (int j = i + 1; j < arr4.length; j++) {
                if (arr4[i] == arr4[j]) {
                    System.out.println("4. " + arr4[i]);
                }
            }

        }

        //5
        String str5 = "madam";
        String reversed5 = "";

        for (int i = str5.length() - 1; i >= 0; i--) {
            reversed5 += str5.charAt(i);
        }
        if (reversed5.equals(str5)) {
            System.out.println("5. Palindrome");
        } else {
            System.out.println("5. Not Palindrome");
        }

        //6
        String str6 = "Java is very easy";

        String[] word6 = str6.split(" ");

        System.out.println("6. " + word6.length);

        //8
        int[] arr8 = {5, 2, 4, 5, 1};
        int max8 = arr8[0]; //5
        int count8 = 0;

        for(int num8 : arr8) {
            if(num8 > max8){
                max8 = num8;
            }
        }
        System.out.println("8. " + max8);

        for(int num8 : arr8) {
            if(num8 == max8){
                count8++;
            }
        }
        System.out.println("8. " + count8);


        //10

        String str10 = "Java is very powerful language";
        String[] word10 = str10.split(" ");
        String longest10 = "";

        System.out.println(Arrays.toString(word10));
        for(String word : word10) {
            if(word.length() > longest10.length()) {
            longest10 = word;}
        }
        System.out.println("10. " + longest10);
    }


}



