package OOPII2;

abstract class Notification {

    private String title;
    private String message;

      public Notification(String title, String message) {
        this.title = title;
        this.message = message;
    }

    public String getTitle() {
        return title;
    }

    public String getMessage() {
        return message;
    }

     public void setTitle(String title) {
        this.title = title;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    //polymorphism
    public abstract void sendNotification();

    protected void printSeparator() {
        System.out.println("-".repeat(50));
    }
}
