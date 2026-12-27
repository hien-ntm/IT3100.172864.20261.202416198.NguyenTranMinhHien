package hust.soict.computerscience.aims.exception;

public class LimitExceededException extends Exception {
    private static final long serialVersionUID = 1L;

    public LimitExceededException() {
        super();
    }

    public LimitExceededException(String message) {
        super(message);
    }

    public LimitExceededException(Throwable cause) {
        super(cause);
    }

    public LimitExceededException(String message, Throwable cause) {
        super(message, cause);
    }
}