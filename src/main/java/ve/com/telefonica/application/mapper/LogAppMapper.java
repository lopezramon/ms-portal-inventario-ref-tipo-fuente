package ve.com.telefonica.application.mapper;

import jakarta.inject.Singleton;
import ve.com.telefonica.application.libs.common.domain.LogPortal;
import ve.com.telefonica.application.libs.common.utils.Utils;
import ve.com.telefonica.grpc.CreateLogPortalRequest;

@Singleton
public class LogAppMapper {

    public CreateLogPortalRequest toRequest(LogPortal req) {
        req = Utils.trimar(req);
        return CreateLogPortalRequest.newBuilder()
                .setCorrelationId(req.getCorrelationId())
                .setCreatedBy(req.getCreatedBy())
                .setDuration(req.getDuration())
                .setEstatusResponse(req.getStatusResponse())
                .setServiceName(req.getServiceName())
                .setServiceRequest(req.getServiceRequest())
                .setServiceResponse(req.getServiceResponse())
                .build();
    }
}