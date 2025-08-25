package ve.com.telefonica.application.libs.common.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class HierarchyRelation {
    Long id;
    Long  refNetworkId;
    Long  refComponentTypeId;
    Long  controlId;
    Long  superiorControlId;
    Integer status;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
    String createdBy;
    String updatedBy;
}
