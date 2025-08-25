package ve.com.telefonica.application.libs.common.utils;

import java.lang.reflect.Field;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;

public class Utils {

    public static String getErrorMessage(Throwable failure) {
        if (failure instanceof ConstraintViolationException) {
            ConstraintViolationException ex = (ConstraintViolationException) failure;
            return Utils.constraintsErrorsToStr(ex.getConstraintViolations());
        }

        return failure.getMessage();
    }

    public static String constraintsErrorsToStr(Set<ConstraintViolation<?>> violations) {
        List<String> errors = new ArrayList<String>();
        for (final ConstraintViolation<?> violation : violations) {
            errors.add(violation.getPropertyPath() + ": " + violation.getMessage());
        }
        return Arrays.toString(errors.toArray());
    }
    
    public static Long toEpochMilli(LocalDateTime localDateTime) {
        Instant instant = localDateTime.atZone(ZoneId.systemDefault()).toInstant();
        return instant.toEpochMilli();
    }
    
    public static LocalDateTime fromEpochMilli(Long epochMilli, ZoneId zoneId) {
        Instant instant = Instant.ofEpochMilli(epochMilli);
        return instant.atZone(zoneId).toLocalDateTime();
    }
    
    public static <T> T trimar(T object) {
        if (object == null) {
            return null;
        }

        for (Field field : object.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            try {
                Object value = field.get(object);
                if (value instanceof String) {
                    field.set(object, ((String) value).trim());
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }

        return object;
    }
}