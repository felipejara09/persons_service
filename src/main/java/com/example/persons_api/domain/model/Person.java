package com.example.persons_api.domain.model;

import java.util.UUID;

public record Person(
        UUID id,
        String name,
        String email
) {
}
