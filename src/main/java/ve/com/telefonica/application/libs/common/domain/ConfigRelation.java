package ve.com.telefonica.application.libs.common.domain;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ConfigRelation {
    Long id;
    Long networkId;
    Long componentTypeId;
    Long networkFatherId;
    Long componentTypeFatherId;
    Integer status;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
    String createdBy;
    String updatedBy;
}
