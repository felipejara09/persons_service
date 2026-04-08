package com.example.persons_api.domain.spi;

import com.example.persons_api.domain.model.Enrollment;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface EnrollmentPersistencePort {
    Mono<Boolean> existsByPersonIdAndBootcampId(UUID personId, UUID bootcampId);
    Flux<Enrollment> findByPersonId(UUID personId);
    Mono<Enrollment> save(Enrollment enrollment);
}
