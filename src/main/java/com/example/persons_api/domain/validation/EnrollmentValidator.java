package com.example.persons_api.domain.validation;

import com.example.persons_api.domain.enums.TechnicalMessage;
import com.example.persons_api.domain.exceptions.BusinessException;
import com.example.persons_api.domain.model.RegisterEnrollmentCommand;
import reactor.core.publisher.Mono;

public final class EnrollmentValidator {

    private EnrollmentValidator() {
        throw new IllegalStateException("Utility class");
    }

    public static Mono<RegisterEnrollmentCommand> validate(RegisterEnrollmentCommand command) {
        if (command.personId() == null) {
            return Mono.error(new BusinessException(TechnicalMessage.PERSON_ID_REQUIRED));
        }

        if (command.bootcampId() == null) {
            return Mono.error(new BusinessException(TechnicalMessage.BOOTCAMP_ID_REQUIRED));
        }

        return Mono.just(command);
    }
}
