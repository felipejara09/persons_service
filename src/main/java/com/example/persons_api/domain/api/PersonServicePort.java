package com.example.persons_api.domain.api;


import com.example.persons_api.domain.model.Enrollment;
import com.example.persons_api.domain.model.RegisterEnrollmentCommand;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface PersonServicePort {
    Mono<Enrollment> enrollPerson(RegisterEnrollmentCommand command);
    Flux<Enrollment> findEnrollmentsByPersonId(UUID personId);
}
