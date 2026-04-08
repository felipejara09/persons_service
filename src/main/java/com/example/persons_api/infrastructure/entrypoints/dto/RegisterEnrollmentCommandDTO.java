package com.example.persons_api.infrastructure.entrypoints.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class RegisterEnrollmentCommandDTO {
    private UUID personId;
    private UUID bootcampId;
}
