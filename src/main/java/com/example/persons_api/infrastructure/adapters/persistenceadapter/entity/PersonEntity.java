package com.example.persons_api.infrastructure.adapters.persistenceadapter.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table("persons")
public class PersonEntity {

    @Id
    private UUID id;
    private String name;
    private String email;
}
