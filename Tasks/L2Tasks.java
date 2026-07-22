package Tasks;

public class L2Tasks {
   public static void main(String[] args) {

        L2Tasks t = new L2Tasks();

        DynamicArray da = new DynamicArray();
        da.add(10);
        da.add(20);
        da.add(30);
        da.print();

        t.stringMethods("Salam");

        int[] arr = {4, 7, 1, 9, 2};
        t.findMinMax(arr);

       t.reverseArray(arr);

       t.isPalindrome("level");

        t.mostRepeatedChar("programming");
    }

    // 2.
    static class DynamicArray {
        private int[] arr;
        private int size;

        public DynamicArray() {
            arr = new int[2];
            size = 0;
        }

        public void add(int value) {
            if (size == arr.length) {
                int[] newArr = new int[arr.length * 2];

                for (int i = 0; i < arr.length; i++) {
                    newArr[i] = arr[i];
                }

                arr = newArr;
            }

            arr[size] = value;
            size++;
        }

        public void print() {
            for (int i = 0; i < size; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }

    // 3.
    public void stringMethods(String text) {
        System.out.println("Original: " + text);
        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Lowercase: " + text.toLowerCase());
        System.out.println("Length: " + text.length());
        System.out.println("Contains 'a': " + text.contains("a"));
    }

    // 4.
    public void findMinMax(int[] arr) {
        int min = arr[0];
        int max = arr[0];

        for (int num : arr) {
            if (num < min) {
                min = num;
            }

            if (num > max) {
                max = num;
            }
        }

        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
    }

    // 5.
    public void reverseArray(int[] arr) {
        System.out.print("Reversed array: ");

        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    // 6.
    public void isPalindrome(String text) {
        String reversed = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }

        if (text.equals(reversed)) {
            System.out.println(text + "Palindrome");
        } else {
            System.out.println(text + "Not Palindrome");
        }
    }

    // 7.
    public void mostRepeatedChar(String text) {
        int maxCount = 0;
        char mostChar = ' ';

        for (int i = 0; i < text.length(); i++) {
            int count = 0;

            for (int j = 0; j < text.length(); j++) {
                if (text.charAt(i) == text.charAt(j)) {
                    count++;
                }
            }

            if (count > maxCount) {
                maxCount = count;
                mostChar = text.charAt(i);
            }
        }

        System.out.println("Most repeat simvol: " + mostChar);
    }
}