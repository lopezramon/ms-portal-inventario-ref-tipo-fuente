package ve.com.telefonica.application.interceptor;

import com.google.gson.Gson;
import io.grpc.*;
import io.quarkus.grpc.GlobalInterceptor;
import io.quarkus.grpc.GrpcClient;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.jboss.logging.Logger;
import ve.com.telefonica.application.mapper.LogAppMapper;
import ve.com.telefonica.application.libs.common.domain.LogPortal;
import ve.com.telefonica.grpc.LogPortalGrpcService;

import java.time.Duration;
import java.time.LocalDateTime;

@GlobalInterceptor
@ApplicationScoped
public class LogInterceptor implements ServerInterceptor {

    private static final Logger LOG = Logger.getLogger(LogInterceptor.class);

    @ConfigProperty(name = "quarkus.application.name")
    String appName;

    @Inject
    LogAppMapper logMapper;

    @GrpcClient
    LogPortalGrpcService logPortalGrpcService;

    @Inject
    Gson mapper;

    @Override
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
                                                                 Metadata metadata,
                                                                 ServerCallHandler<ReqT, RespT> next) {

        final LocalDateTime startAt = LocalDateTime.now();
        final String correlationId = metadata.get(Metadata.Key.of("X-CORRELATION-ID", Metadata.ASCII_STRING_MARSHALLER));
        final LogPortal logPortal = LogPortal
                .builder()
                .correlationId(correlationId)
                .serviceName(appName)
                .createdBy(appName)
                .statusResponse(200)
                .build();

        ServerCall<ReqT, RespT> listener = new ForwardingServerCall.SimpleForwardingServerCall<ReqT, RespT>(call) {
            @Override
            public void sendMessage(RespT message) {
                String res = mapper.toJson(message);
                res = res.replaceAll("_\":", "\":");
                logPortal.setServiceResponse(res);
                super.sendMessage(message);
            }
        };

        return new ForwardingServerCallListener.SimpleForwardingServerCallListener<ReqT>(next.startCall(listener, metadata)) {
            @Override
            public void onMessage(ReqT message) {
                String res = mapper.toJson(message);
                res = res.replaceAll("_\":", "\":");
                logPortal.setServiceRequest(res);
                super.onMessage(message);
            }

            @Override
            public void onComplete() {
                super.onComplete();
                LocalDateTime endAt = LocalDateTime.now();
                Duration duration = Duration.between(startAt, endAt);
                logPortal.setDuration((int) duration.toMillis());
                logPortalGrpcService
                        .create(logMapper.toRequest(logPortal))
                        .subscribe().with(
                        item -> {
                        },
                        failure -> {
                            LOG.error(failure);
                        });
            }
        };
    }

}
