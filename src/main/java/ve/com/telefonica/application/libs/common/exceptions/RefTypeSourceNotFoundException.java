package ve.com.telefonica.application.libs.common.exceptions;

public class RefTypeSourceNotFoundException extends RuntimeException {
    public RefTypeSourceNotFoundException() {
        super("Item not found");
    }

    public RefTypeSourceNotFoundException(String message) {
        super(message);
    }

    public RefTypeSourceNotFoundException(Throwable cause) {
        super(cause);
    }

    public RefTypeSourceNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
