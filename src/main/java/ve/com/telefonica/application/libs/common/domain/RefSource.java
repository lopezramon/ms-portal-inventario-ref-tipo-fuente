package ve.com.telefonica.application.libs.common.domain;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Getter
@Setter
public class RefSource {
    Long id;
    String label;
    String name;
    Integer status;
    @NotNull
    Long refNetworkId;
    String refNetworkLabel;
    @NotNull
    Long refComponentTypeId;
    String refComponentTypeLabel;
    @NotNull
    Long refTypeSourceId;
    String refTypeSourceLabel;
    String version;
    String loginSource;
    String passwordSource;
    String ipAddress;
    String acronym;
//    String attribute;
    String managerClass;
    String manager;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
    String createdBy;
    String updatedBy;
}
