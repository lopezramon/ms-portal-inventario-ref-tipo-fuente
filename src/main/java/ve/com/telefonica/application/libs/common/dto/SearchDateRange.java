package ve.com.telefonica.application.libs.common.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SearchDateRange {
    LocalDateTime createdStartDate;
    LocalDateTime createdEndDate;
}
