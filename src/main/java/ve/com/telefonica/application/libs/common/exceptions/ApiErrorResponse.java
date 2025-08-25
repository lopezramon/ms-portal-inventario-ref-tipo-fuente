package ve.com.telefonica.application.libs.common.exceptions;

import ve.com.telefonica.application.libs.common.dto.GeneralResponseDto;

public class ApiErrorResponse extends GeneralResponseDto<ApiError> {
    private ApiErrorResponse() {}
    public ApiErrorResponse(ApiError data) {
        super(data);
        this.setSuccess(false);
    }
}
