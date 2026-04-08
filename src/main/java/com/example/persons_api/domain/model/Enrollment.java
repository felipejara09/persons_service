package com.example.persons_api.domain.model;

import java.time.LocalDate;
import java.util.UUID;

public record Enrollment(
        UUID id,
        UUID personId,
        UUID bootcampId,
        LocalDate enrolledAt
) {
}