package ve.com.telefonica.application.libs.common.exceptions;

public class ComponentNotFoundException extends RuntimeException {
    public ComponentNotFoundException() {
        super("Component item not found");
    }

    public ComponentNotFoundException(String message) {
        super(message);
    }

    public ComponentNotFoundException(Throwable cause) {
        super(cause);
    }

    public ComponentNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
