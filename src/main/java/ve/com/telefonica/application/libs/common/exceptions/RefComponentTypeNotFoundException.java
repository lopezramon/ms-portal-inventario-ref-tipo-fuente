package ve.com.telefonica.application.libs.common.exceptions;

public class RefComponentTypeNotFoundException extends RuntimeException {
    public RefComponentTypeNotFoundException() {
        super("Item not found");
    }

    public RefComponentTypeNotFoundException(String message) {
        super(message);
    }

    public RefComponentTypeNotFoundException(Throwable cause) {
        super(cause);
    }

    public RefComponentTypeNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
