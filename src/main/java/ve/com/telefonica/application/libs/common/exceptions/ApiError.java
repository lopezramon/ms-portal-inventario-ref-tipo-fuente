package ve.com.telefonica.application.libs.common.exceptions;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ApiError {
    private String code;
    private String status;
    private String message;
    private List<String> errors;
}