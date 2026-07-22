package Exception1.exceptions;

public class InvalidLoanTermException extends RuntimeException {
    public InvalidLoanTermException(String message) {
        super(message);
    }
}
