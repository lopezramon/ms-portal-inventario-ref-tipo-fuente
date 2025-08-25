package ve.com.telefonica.application.libs.common.exceptions;

public class RefConfigDataNotFoundException extends RuntimeException {
    public RefConfigDataNotFoundException() {
        super("Item not found");
    }

    public RefConfigDataNotFoundException(String message) {
        super(message);
    }

    public RefConfigDataNotFoundException(Throwable cause) {
        super(cause);
    }

    public RefConfigDataNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
