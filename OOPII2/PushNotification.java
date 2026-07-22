package OOPII2;

class PushNotification extends Notification {

    private String deviceToken;
    private String platform;   // "Android", "iOS"

    public PushNotification(String title, String message, String deviceToken, String platform) {
        super(title, message);
        this.deviceToken = deviceToken;
        this.platform = platform;
    }

    public String getDeviceToken() {
        return deviceToken;
    }

    public String getPlatform() {
        return platform;
    }

    @Override
    public void sendNotification() {
        printSeparator();
        System.out.println("Push bildirisi gonderildi");
        System.out.println("Platform: " + platform);
        System.out.println("Token   : " + deviceToken.substring(0, 8) + "****");
        System.out.println("Title   : " + getTitle());
        System.out.println("Rext    : " + getMessage());

    }
}
