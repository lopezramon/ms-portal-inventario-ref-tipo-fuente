package ve.com.telefonica.application.libs.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SearchConfigRelation {
    
	Long id;

    Long networkId;
    
    Long componentTypeId;
    
    Long networkFatherId;
    
    Long componentTypeFatherId;

	Integer status;
     
}
