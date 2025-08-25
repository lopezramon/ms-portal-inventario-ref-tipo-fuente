package ve.com.telefonica.application.libs.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class DetailStatComponent {
    Long id;
    String label;
    String name;
    Double percentage;
    Integer quantity;
}
