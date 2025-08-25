package ve.com.telefonica.application.libs.common.exceptions;

public class RefNetworkNotFoundException extends RuntimeException {
    public RefNetworkNotFoundException() {
        super("Item not found");
    }

    public RefNetworkNotFoundException(String message) {
        super(message);
    }

    public RefNetworkNotFoundException(Throwable cause) {
        super(cause);
    }

    public RefNetworkNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
