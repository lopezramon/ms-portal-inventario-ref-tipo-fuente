package ve.com.telefonica.application.validators;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import ve.com.telefonica.application.libs.common.domain.RefTypeSource;
import ve.com.telefonica.application.libs.common.validator.RefSourceIdCheck;

import java.util.Set;

@ApplicationScoped
public class RefTypeSourceAppValidator {

    @Inject
    Validator validator;

    public RefTypeSource validate(RefTypeSource refTypeSource) {
        Set<ConstraintViolation<RefTypeSource>> violations = validator.validate(refTypeSource);
        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }
        return refTypeSource;
    }

    public RefTypeSource validateWithId(RefTypeSource refTypeSource) {
        Set<ConstraintViolation<RefTypeSource>> violations = validator.validate(refTypeSource, RefSourceIdCheck.class);
        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }
        return refTypeSource;
    }
}
