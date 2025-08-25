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
public class RefComponentType {
    Long id;
    String label;
    String name;
    Integer status;
    String commentApproval;
    String tipo;
    Boolean flagAlone;
    /*Guillermo List<Map<String, Object>> configAttributes;
    List<Map<String, Object>> configServices;*/
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
    String createdBy;
    String updatedBy;
}
