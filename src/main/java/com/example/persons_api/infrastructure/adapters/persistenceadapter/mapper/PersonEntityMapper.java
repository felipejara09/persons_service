package com.example.persons_api.infrastructure.adapters.persistenceadapter.mapper;

import com.example.persons_api.domain.model.Enrollment;
import com.example.persons_api.domain.model.Person;
import com.example.persons_api.infrastructure.adapters.persistenceadapter.entity.PersonEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PersonEntityMapper {
    Person toDomain(PersonEntity entity);
    PersonEntity toEntity(Person person);
}
