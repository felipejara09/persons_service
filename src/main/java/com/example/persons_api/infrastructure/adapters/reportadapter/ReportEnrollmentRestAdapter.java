package com.example.persons_api.infrastructure.adapters.reportadapter;

import com.example.persons_api.domain.model.Enrollment;
import com.example.persons_api.domain.spi.EnrollmentReportPublisherPort;
import com.example.persons_api.domain.spi.PersonPersistencePort;
import com.example.persons_api.infrastructure.adapters.reportadapter.dto.RegisterEnrollmentReportCommandDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@Slf4j
public class ReportEnrollmentRestAdapter implements EnrollmentReportPublisherPort {

    private final PersonPersistencePort personPersistencePort;
    private final WebClient reportWebClient;

    @Override
    public void publishEnrollmentCreated(Enrollment enrollment) {
        personPersistencePort.findById(enrollment.personId())
                .flatMap(person -> reportWebClient.post()
                        .uri("/api/v1/internal/reports/enrollments")
                        .bodyValue(new RegisterEnrollmentReportCommandDTO(
                                enrollment.bootcampId(),
                                enrollment.personId(),
                                person.name(),
                                person.email(),
                                enrollment.enrolledAt()
                        ))
                        .retrieve()
                        .bodyToMono(Void.class)
                )
                .doOnError(error -> log.error("Could not publish enrollment report for enrollment {}", enrollment.id(), error))
                .onErrorResume(error -> Mono.empty())
                .subscribe();
    }
}
