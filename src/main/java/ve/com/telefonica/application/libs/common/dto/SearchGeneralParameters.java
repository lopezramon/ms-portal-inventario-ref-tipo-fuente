package ve.com.telefonica.application.libs.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SearchGeneralParameters {
    int page;
    int limit;
    String query;
    String orderBy;
}