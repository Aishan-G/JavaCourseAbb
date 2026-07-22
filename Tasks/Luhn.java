package Tasks;

public class Luhn {
    public static void main(String[] args) {
        System.out.println(isValidCard("4532015112830366"));
        //System.out.println(isValidCard("1234567890123456"));
    }

    public static boolean isValidCard(String cardNumber) {
        int sum = 0;

        for (int i = 0; i < cardNumber.length(); i++) {
            char ch = cardNumber.charAt(cardNumber.length() - 1 - i);
            int rev = ch - '0';
           // System.out.println("length=" + cardNumber.length() + " i=" + i + "  char=" + ch + "  reverse=" + rev);

            if (i % 2 == 1) {
                rev *= 2;
               // System.out.println("  Ikiqat: reverse=" + rev);
                if (rev > 9) {
                    rev = rev - 9;
                    //System.out.println("  9 cixildi: reverse=" + rev);
                }
            }
            sum += rev;
          //  System.out.println("  sum=" + sum);
        }
        return sum % 10 == 0;
    }
}