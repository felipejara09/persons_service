package com.example.persons_api.infrastructure.entrypoints.dto;

import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class EnrollmentDTO {
    private UUID id;
    private UUID personId;
    private UUID bootcampId;
    private LocalDate enrolledAt;
}
