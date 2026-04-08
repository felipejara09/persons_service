package com.example.persons_api.domain.model;

import java.util.UUID;

public record RegisterEnrollmentCommand(
        UUID personId,
        UUID bootcampId
) {
}
