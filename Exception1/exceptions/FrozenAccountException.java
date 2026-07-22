package Exception1.exceptions;

public class FrozenAccountException extends RuntimeException {
    public FrozenAccountException(String message) {
        super(message);
    }
}
