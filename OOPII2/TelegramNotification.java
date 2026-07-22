package OOPII2;

class TelegramNotification extends Notification {

    private String chatId;

    public TelegramNotification(String title, String message, String telegramId) {
        super(title, message);
        this.chatId = telegramId;
    }

    public String getChatId() {
        return chatId;
    }

    public void setChatId(String chatId) {
        this.chatId = chatId;
    }

    @Override
    public void sendNotification() {
        printSeparator();
        System.out.println("Telegram bildirisi gonderildi");
        System.out.println("İd    : " + chatId);
        System.out.println("Title : " + getTitle());
        System.out.println("Text  : " + getMessage());
    }
}

