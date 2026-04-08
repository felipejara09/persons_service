package com.example.persons_api.infrastructure.adapters.persistenceadapter.mapper;

import com.example.persons_api.domain.model.Enrollment;
import com.example.persons_api.infrastructure.adapters.persistenceadapter.entity.EnrollmentEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EnrollmentEntityMapper {
    Enrollment toDomain(EnrollmentEntity entity);
    EnrollmentEntity toEntity(Enrollment enrollment);
}
