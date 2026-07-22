package OOPII2;

class MainNotification {
    public static void main(String[] args) {

        System.out.println("---Bank Bildiris Sistemi ---");

        Notification[] notifications = {
                new EmailNotification(
                        "Odenisin tesdiqi",
                        "250.00 AZN mebleginde AZIPS odenisiniz ugurludur.",
                        "musteri@abb-bank.az"
                ),
                new SmsNotification(
                        "OTP kodu",
                        "Emeliyyati tesdiqlemek ucun kod: 123456",
                        "+994501234567"
                ),
                new TelegramNotification(
                        "Hesab xeberdarligi",
                        "Hesabiniza yeni cihazdan giris edildi. Siz deyilsinizse, parolunuzu deyisin.",
                        "id_112233"
                ),
                new PushNotification(
                        "Kocurme",
                        "Hesabiniza 1500.00 AZN daxil oldu.",
                        "abc123def321token",
                        "Android"
                )
        };

        for (Notification n : notifications) {
            n.sendNotification();
        }
    }
}

