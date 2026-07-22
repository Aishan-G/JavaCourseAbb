package OOPII2;

class EmailNotification extends Notification {

    private String recipientEmail;

    public EmailNotification(String title, String message, String recipientEmail) {
        super(title, message);
        this.recipientEmail = recipientEmail;
    }

    public String getRecipientEmail() {
        return recipientEmail;
    }

    public void setRecipientEmail(String email) {
        this.recipientEmail = email;
    }

    @Override
    public void sendNotification() {
        printSeparator();
        System.out.println("E-mail bildirisi gonderildi");
        System.out.println("To      : " + recipientEmail);
        System.out.println("Subject : " + getTitle());
        System.out.println("Message : " + getMessage());
    }
}

