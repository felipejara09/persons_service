package com.example.persons_api.infrastructure.adapters.bootcampadapter.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class BootcampResponseDTO {
    private UUID id;
    private String name;
    private String description;
    private LocalDate launchDate;
    private Integer duration;
    private List<UUID> capabilityIds;
}
