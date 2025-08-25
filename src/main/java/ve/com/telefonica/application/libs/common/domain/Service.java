package ve.com.telefonica.application.libs.common.domain;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.groups.Default;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ve.com.telefonica.application.libs.common.validator.AttributeJsonValueValidator;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Service {
    Long id;
    @NotNull
    Long controlId;
    @NotNull
    @NotEmpty
    String label;
    @NotNull
    @NotEmpty
    String name;
    Integer status;
    @NotNull
    @NotEmpty
    String attribute;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
    String createdBy;
    String updatedBy;
}
