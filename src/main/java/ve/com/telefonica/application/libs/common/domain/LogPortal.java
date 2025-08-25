package ve.com.telefonica.application.libs.common.domain;


import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LogPortal {
    String correlationId;
    String serviceName;
    String serviceRequest;
    String serviceResponse;
    Integer statusResponse;
    Integer duration;
    String createdBy;
    String updatedBy;
}
