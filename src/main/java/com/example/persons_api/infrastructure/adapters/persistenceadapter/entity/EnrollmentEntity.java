package com.example.persons_api.infrastructure.adapters.persistenceadapter.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table("enrollments")
public class EnrollmentEntity {

    @Id
    private UUID id;

    @Column("person_id")
    private UUID personId;

    @Column("bootcamp_id")
    private UUID bootcampId;

    @Column("enrolled_at")
    private LocalDate enrolledAt;
}
