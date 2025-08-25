package ve.com.telefonica.application.libs.common.exceptions;

public class LogPortalNotFoundException extends RuntimeException {
    public LogPortalNotFoundException() {
        super("Log item not found");
    }

    public LogPortalNotFoundException(String message) {
        super(message);
    }

    public LogPortalNotFoundException(Throwable cause) {
        super(cause);
    }

    public LogPortalNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
