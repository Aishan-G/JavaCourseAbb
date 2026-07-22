package Exception1.exceptions;

public class DailyLimitExceedException extends RuntimeException {
    public DailyLimitExceedException(String message) {
        super(message);
    }
}
