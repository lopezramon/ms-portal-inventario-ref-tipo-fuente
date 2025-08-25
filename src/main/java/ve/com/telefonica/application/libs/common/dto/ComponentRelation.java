package ve.com.telefonica.application.libs.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ve.com.telefonica.application.libs.common.domain.Component;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ComponentRelation {
    Long componentId;
    PaginationDto<Component> parents;
    PaginationDto<Component> children;

}
