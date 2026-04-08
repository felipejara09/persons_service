package com.example.persons_api.domain.model;

import java.time.LocalDate;
import java.util.UUID;

public record BootcampInfo(
        UUID id,
        String name,
        LocalDate launchDate,
        Integer duration
) {
}
