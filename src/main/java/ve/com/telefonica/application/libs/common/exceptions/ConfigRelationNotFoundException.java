package ve.com.telefonica.application.libs.common.exceptions;

public class ConfigRelationNotFoundException extends RuntimeException {
    public ConfigRelationNotFoundException() {
        super("Item not found");
    }

    public ConfigRelationNotFoundException(String message) {
        super(message);
    }

    public ConfigRelationNotFoundException(Throwable cause) {
        super(cause);
    }

    public ConfigRelationNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
