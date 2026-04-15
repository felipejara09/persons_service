package com.example.persons_api.domain.usecase;

import com.example.persons_api.domain.constants.DomainConstants;
import com.example.persons_api.domain.enums.TechnicalMessage;
import com.example.persons_api.domain.exceptions.BusinessException;
import com.example.persons_api.domain.model.BootcampInfo;
import com.example.persons_api.domain.model.Enrollment;
import com.example.persons_api.domain.model.RegisterEnrollmentCommand;
import com.example.persons_api.domain.spi.BootcampGatewayPort;
import com.example.persons_api.domain.spi.EnrollmentPersistencePort;
import com.example.persons_api.domain.spi.EnrollmentReportPublisherPort;
import com.example.persons_api.domain.spi.PersonPersistencePort;
import com.example.persons_api.domain.api.PersonServicePort;
import com.example.persons_api.domain.validation.EnrollmentValidator;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
public class PersonUseCase implements PersonServicePort {

    private final PersonPersistencePort personPersistencePort;
    private final EnrollmentPersistencePort enrollmentPersistencePort;
    private final BootcampGatewayPort bootcampGatewayPort;
    private final EnrollmentReportPublisherPort enrollmentReportPublisherPort;

    @Override
    public Mono<Enrollment> enrollPerson(RegisterEnrollmentCommand command) {
        return Mono.just(command)
                .flatMap(EnrollmentValidator::validate)
                .flatMap(validCommand ->
                        validatePersonExists(validCommand.personId())
                                .then(validateNotAlreadyEnrolled(validCommand.personId(), validCommand.bootcampId()))
                                .then(bootcampGatewayPort.findById(validCommand.bootcampId()))
                                .flatMap(targetBootcamp ->
                                        validateEnrollmentRules(validCommand.personId(), targetBootcamp)
                                                .then(saveEnrollment(validCommand))
                                )
                )
                .doOnSuccess(enrollmentReportPublisherPort::publishEnrollmentCreated);
    }

    @Override
    public Flux<Enrollment> findEnrollmentsByPersonId(UUID personId) {
        return validatePersonExists(personId)
                .thenMany(enrollmentPersistencePort.findByPersonId(personId));
    }

    private Mono<Void> validatePersonExists(UUID personId) {
        return personPersistencePort.existsById(personId)
                .flatMap(exists -> Boolean.TRUE.equals(exists)
                        ? Mono.empty()
                        : Mono.error(new BusinessException(TechnicalMessage.PERSON_NOT_FOUND)));
    }

    private Mono<Void> validateNotAlreadyEnrolled(UUID personId, UUID bootcampId) {
        return enrollmentPersistencePort.existsByPersonIdAndBootcampId(personId, bootcampId)
                .flatMap(exists -> Boolean.TRUE.equals(exists)
                        ? Mono.error(new BusinessException(TechnicalMessage.PERSON_ALREADY_ENROLLED))
                        : Mono.empty());
    }

    private Mono<Void> validateEnrollmentRules(UUID personId, BootcampInfo targetBootcamp) {
        return enrollmentPersistencePort.findByPersonId(personId)
                .collectList()
                .flatMap(existingEnrollments -> {
                    if (existingEnrollments.size() >= DomainConstants.MAX_BOOTCAMPS_PER_PERSON) {
                        return Mono.error(new BusinessException(TechnicalMessage.MAX_BOOTCAMPS_REACHED));
                    }

                    return validateNoDateOverlap(existingEnrollments, targetBootcamp);
                });
    }

    private Mono<Void> validateNoDateOverlap(List<Enrollment> enrollments, BootcampInfo targetBootcamp) {
        if (enrollments.isEmpty()) {
            return Mono.empty();
        }

        LocalDate targetStart = targetBootcamp.launchDate();
        LocalDate targetEnd = calculateEndDate(targetBootcamp.launchDate(), targetBootcamp.duration());

        return Flux.fromIterable(enrollments)
                .flatMap(enrollment -> bootcampGatewayPort.findById(enrollment.bootcampId()))
                .any(existingBootcamp -> {
                    LocalDate existingStart = existingBootcamp.launchDate();
                    LocalDate existingEnd = calculateEndDate(existingBootcamp.launchDate(), existingBootcamp.duration());
                    return overlaps(targetStart, targetEnd, existingStart, existingEnd);
                })
                .flatMap(hasOverlap -> Boolean.TRUE.equals(hasOverlap)
                        ? Mono.error(new BusinessException(TechnicalMessage.BOOTCAMP_DATE_OVERLAP))
                        : Mono.empty());
    }

    private Mono<Enrollment> saveEnrollment(RegisterEnrollmentCommand command) {
        Enrollment enrollment = new Enrollment(
                null,
                command.personId(),
                command.bootcampId(),
                LocalDate.now()
        );

        return enrollmentPersistencePort.save(enrollment);
    }

    private LocalDate calculateEndDate(LocalDate launchDate, Integer duration) {
        return launchDate.plusWeeks(duration).minusDays(1);
    }

    private boolean overlaps(LocalDate start1, LocalDate end1, LocalDate start2, LocalDate end2) {
        return !end1.isBefore(start2) && !end2.isBefore(start1);
    }
}

