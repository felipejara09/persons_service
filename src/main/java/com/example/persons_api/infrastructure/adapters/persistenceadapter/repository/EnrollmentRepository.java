package com.example.persons_api.infrastructure.adapters.persistenceadapter.repository;

import com.example.persons_api.infrastructure.adapters.persistenceadapter.entity.EnrollmentEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface EnrollmentRepository extends ReactiveCrudRepository<EnrollmentEntity, UUID> {
    Mono<Boolean> existsByPersonIdAndBootcampId(UUID personId, UUID bootcampId);
    Flux<EnrollmentEntity> findAllByPersonId(UUID personId);
}
