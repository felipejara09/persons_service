package com.example.persons_api.infrastructure.adapters.reportadapter.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterEnrollmentReportCommandDTO {
    private UUID bootcampId;
    private UUID personId;
    private String personName;
    private String personEmail;
    private LocalDate enrolledAt;
}
