package com.example.persons_api.domain.spi;

import com.example.persons_api.domain.model.Enrollment;
import com.example.persons_api.domain.model.Person;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface PersonPersistencePort {
    Mono<Boolean> existsById(UUID personId);
    Mono<Person> findById(UUID personId);
}
