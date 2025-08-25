package ve.com.telefonica.application.libs.common.domain;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ConfigData {
    Long id;
    Long componentTypeId;
    Long networkId;
    Integer status;
    List<Map<String, Object>> configAttributes;
    List<Map<String, Object>> configServices;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
    String createdBy;
    String updatedBy;
}
