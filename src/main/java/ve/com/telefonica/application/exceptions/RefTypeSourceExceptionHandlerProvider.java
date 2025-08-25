package ve.com.telefonica.application.exceptions;

import io.grpc.Metadata;
import io.grpc.ServerCall;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import io.quarkus.grpc.ExceptionHandler;
import io.quarkus.grpc.ExceptionHandlerProvider;
import jakarta.transaction.RollbackException;
import jakarta.validation.ConstraintViolationException;
import org.jboss.logging.Logger;
import ve.com.telefonica.application.libs.common.exceptions.RefSourceNotFoundException;
import ve.com.telefonica.application.libs.common.utils.Utils;

public class RefTypeSourceExceptionHandlerProvider implements ExceptionHandlerProvider {
    private static final Logger LOG = Logger.getLogger(RefTypeSourceExceptionHandlerProvider.class);

    @Override
    public <ReqT, RespT> ExceptionHandler<ReqT, RespT> createHandler(
            ServerCall.Listener<ReqT> listener, ServerCall<ReqT, RespT> call, Metadata metadata) {
        return new SourceExceptionHandler<>(listener, call, metadata);
    }

    @Override
    public Throwable transform(Throwable t) {
        if (t instanceof RefSourceNotFoundException e) {
            return new StatusRuntimeException(Status.DATA_LOSS.withDescription(e.getMessage()));
        } else if (t instanceof ConstraintViolationException e) {
            return new StatusRuntimeException(Status.DATA_LOSS.withDescription(Utils.getErrorMessage(e)));
        } else if (t instanceof RollbackException e) {
            return new StatusRuntimeException(Status.ALREADY_EXISTS.withDescription(Utils.getErrorMessage(e)));
        } else if (t instanceof jakarta.transaction.RollbackException e) {
            return new StatusRuntimeException(Status.ALREADY_EXISTS.withDescription(Utils.getErrorMessage(e)));
        } else {
            return ExceptionHandlerProvider.toStatusException(t, true);
        }
    }

    private static class SourceExceptionHandler<A, B> extends ExceptionHandler<A, B> {
        public SourceExceptionHandler(
                ServerCall.Listener<A> listener,
                ServerCall<A, B> call, Metadata metadata
        ) {
            super(listener, call, metadata);
        }

        @Override
        protected void handleException(Throwable t, ServerCall<A, B> call, Metadata metadata) {
            StatusRuntimeException sre = (StatusRuntimeException) ExceptionHandlerProvider.toStatusException(t, true);
            Metadata trailers = sre.getTrailers() != null ? sre.getTrailers() : metadata;
            call.close(sre.getStatus(), trailers);
        }
    }
}
