package Exception1.exceptions;

public class ActiveOverdueLoanException extends RuntimeException {
    public ActiveOverdueLoanException(String message) {
        super(message);
    }
}
