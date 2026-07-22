package OOPII2;

class SmsNotification extends Notification {

    private String phoneNumber;

    public SmsNotification(String title, String message, String phoneNumber) {
        super(title, message);
        this.phoneNumber = phoneNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void sendNotification() {
        String smsText = getMessage();
        printSeparator();
        System.out.println("Sms bildirisi gonderildi");
        System.out.println("Number : " + phoneNumber);
        System.out.println("Text   : " + smsText);
    }
}

