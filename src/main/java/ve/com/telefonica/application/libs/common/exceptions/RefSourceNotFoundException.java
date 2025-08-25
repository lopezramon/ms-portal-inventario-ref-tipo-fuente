package ve.com.telefonica.application.libs.common.exceptions;

public class RefSourceNotFoundException extends RuntimeException {
    public RefSourceNotFoundException() {
        super("Ref source item not found");
    }

    public RefSourceNotFoundException(String message) {
        super(message);
    }

    public RefSourceNotFoundException(Throwable cause) {
        super(cause);
    }

    public RefSourceNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
