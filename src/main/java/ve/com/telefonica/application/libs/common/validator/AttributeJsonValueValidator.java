package ve.com.telefonica.application.libs.common.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;

@Target({ FIELD })
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = AttributeJsonValueValidatorHandler.class)
public @interface AttributeJsonValueValidator {
    String message() default "Invalid json data";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    String schemaJsonDesc();
}