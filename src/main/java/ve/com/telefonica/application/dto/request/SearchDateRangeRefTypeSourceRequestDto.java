package ve.com.telefonica.application.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SearchDateRangeRefTypeSourceRequestDto {

    @NotNull
    LocalDateTime createdStartDate;

    @NotNull
    LocalDateTime createdEndDate;
}


