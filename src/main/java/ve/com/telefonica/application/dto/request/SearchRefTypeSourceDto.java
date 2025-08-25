package ve.com.telefonica.application.dto.request;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SearchRefTypeSourceDto {
    String label;
    String name;
    String status;
}
