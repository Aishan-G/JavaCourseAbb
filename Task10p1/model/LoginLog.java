package Task10p1.model;
public class LoginLog {
    public int userId;
    public String status;

    public LoginLog(int userId, String status) {
        this.userId = userId;
        this.status = status;
    }
    @Override
    public String toString() {
        return " {userId=" + userId + ", status='" + status + "'}";
    }
}
