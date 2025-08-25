package ve.com.telefonica.application.libs.common.validator;

import com.networknt.schema.*;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.jboss.logging.Logger;

import java.util.Set;

public class AttributeJsonValueValidatorHandler implements ConstraintValidator<AttributeJsonValueValidator, String> {
    private static final Logger LOG = Logger.getLogger(AttributeJsonValueValidatorHandler.class);

    private AttributeJsonValueValidator attributeJsonValueValidator;

    public void initialize(AttributeJsonValueValidator constraintAnnotation) {
        attributeJsonValueValidator = constraintAnnotation;
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {

        JsonSchemaFactory jsonSchemaFactory = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V202012);

        JsonSchema schema = jsonSchemaFactory.getSchema(AttributeJsonValueValidatorHandler.class.getResourceAsStream(attributeJsonValueValidator.schemaJsonDesc()));

        Set<ValidationMessage> assertions = schema.validate(value, InputFormat.JSON, executionContext -> {
            executionContext.getExecutionConfig().setFormatAssertionsEnabled(true);
        });

        assertions.stream().forEach(i->{
            LOG.error(i.getError());
        });

        return assertions.isEmpty();
    }
}