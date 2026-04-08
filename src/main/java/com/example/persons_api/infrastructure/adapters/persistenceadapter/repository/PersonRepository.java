package com.example.persons_api.infrastructure.adapters.persistenceadapter.repository;

import com.example.persons_api.infrastructure.adapters.persistenceadapter.entity.PersonEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.UUID;


@Repository
public interface PersonRepository extends ReactiveCrudRepository<PersonEntity, UUID> {
}
