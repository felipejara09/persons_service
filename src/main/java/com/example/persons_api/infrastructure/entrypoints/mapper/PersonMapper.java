package com.example.persons_api.infrastructure.entrypoints.mapper;

import com.example.persons_api.domain.model.Enrollment;
import com.example.persons_api.domain.model.RegisterEnrollmentCommand;
import com.example.persons_api.infrastructure.entrypoints.dto.EnrollmentDTO;
import com.example.persons_api.infrastructure.entrypoints.dto.RegisterEnrollmentCommandDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PersonMapper {

    RegisterEnrollmentCommand toCommand(RegisterEnrollmentCommandDTO dto);

    EnrollmentDTO toDto(Enrollment enrollment);
}
