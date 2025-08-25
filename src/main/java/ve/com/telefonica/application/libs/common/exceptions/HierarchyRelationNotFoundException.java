package ve.com.telefonica.application.libs.common.exceptions;

public class HierarchyRelationNotFoundException extends RuntimeException {
    public HierarchyRelationNotFoundException() {
        super("Hierarchy relation item not found");
    }

    public HierarchyRelationNotFoundException(String message) {
        super(message);
    }

    public HierarchyRelationNotFoundException(Throwable cause) {
        super(cause);
    }

    public HierarchyRelationNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
