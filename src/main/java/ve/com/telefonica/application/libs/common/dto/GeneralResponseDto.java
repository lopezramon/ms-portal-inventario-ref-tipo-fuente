package ve.com.telefonica.application.libs.common.dto;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

import lombok.Data;

@Data
public class GeneralResponseDto<T>{

    boolean success = true;
    T data;
    long timestamp;

    public GeneralResponseDto() {
        timestamp = LocalDateTime.now().toInstant(ZoneOffset.UTC).toEpochMilli();
    }

    public GeneralResponseDto(T data) {
        this.data = data;
        timestamp = LocalDateTime.now().toInstant(ZoneOffset.UTC).toEpochMilli();
    }

    public GeneralResponseDto(T data, boolean success) {
        this.data = data;
        this.success = success;
        timestamp = LocalDateTime.now().toInstant(ZoneOffset.UTC).toEpochMilli();
    }
}
