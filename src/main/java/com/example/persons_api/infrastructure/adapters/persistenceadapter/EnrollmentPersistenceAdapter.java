package com.example.persons_api.infrastructure.adapters.persistenceadapter;

import com.example.persons_api.domain.model.Enrollment;
import com.example.persons_api.domain.spi.EnrollmentPersistencePort;
import com.example.persons_api.infrastructure.adapters.persistenceadapter.mapper.EnrollmentEntityMapper;
import com.example.persons_api.infrastructure.adapters.persistenceadapter.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RequiredArgsConstructor
public class EnrollmentPersistenceAdapter implements EnrollmentPersistencePort {

    private final EnrollmentRepository enrollmentRepository;
    private final EnrollmentEntityMapper enrollmentEntityMapper;
    private final TransactionalOperator transactionalOperator;

    @Override
    public Mono<Boolean> existsByPersonIdAndBootcampId(UUID personId, UUID bootcampId) {
        return enrollmentRepository.existsByPersonIdAndBootcampId(personId, bootcampId);
    }

    @Override
    public Flux<Enrollment> findByPersonId(UUID personId) {
        return enrollmentRepository.findAllByPersonId(personId)
                .map(enrollmentEntityMapper::toDomain);
    }

    @Override
    public Mono<Enrollment> save(Enrollment enrollment) {
        return enrollmentRepository.save(enrollmentEntityMapper.toEntity(enrollment))
                .map(enrollmentEntityMapper::toDomain)
                .as(transactionalOperator::transactional);
    }
}
