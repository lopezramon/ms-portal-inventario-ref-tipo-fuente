package ve.com.telefonica.application.libs.common.exceptions;

public class ControlNotFoundException extends RuntimeException {
    public ControlNotFoundException() {
        super("Item not found");
    }

    public ControlNotFoundException(String message) {
        super(message);
    }

    public ControlNotFoundException(Throwable cause) {
        super(cause);
    }

    public ControlNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
