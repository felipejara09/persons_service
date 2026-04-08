package com.example.persons_api.infrastructure.entrypoints.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class PersonDTO {
    private UUID id;
    private String name;
    private String email;
}
