package com.example.persons_api.infrastructure.adapters.persistenceadapter;

import com.example.persons_api.domain.model.Person;
import com.example.persons_api.domain.spi.PersonPersistencePort;
import com.example.persons_api.infrastructure.adapters.persistenceadapter.mapper.PersonEntityMapper;
import com.example.persons_api.infrastructure.adapters.persistenceadapter.repository.PersonRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;

@AllArgsConstructor
public class PersonPersistenceAdapter implements PersonPersistencePort {

    private final PersonRepository personRepository;
    private final PersonEntityMapper personEntityMapper;

    @Override
    public Mono<Boolean> existsById(UUID personId) {
        return personRepository.existsById(personId);
    }

    @Override
    public Mono<Person> findById(UUID personId) {
        return personRepository.findById(personId)
                .map(personEntityMapper::toDomain);
    }
}
