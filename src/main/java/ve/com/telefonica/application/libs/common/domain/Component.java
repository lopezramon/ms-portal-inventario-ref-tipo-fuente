package ve.com.telefonica.application.libs.common.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Component {
    Long id;
    Integer status;
    String code;
    Control control;
    Long controlId;
    String controlLabel;
    String controlName;
    String service;
    Boolean serviceModified;
    Long stationId;
    Long refSourceId;
    String refSourceLabel;
    Long componentId;
    Long regionId;
    Long refNetworkId;
    String refNetworkLabel;
    Long refComponentTypeId;
    String refComponentTypeLabel;
    String attribute;
    String approvalComment;
    String observation;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
    String createdBy;
    String updatedBy;


}