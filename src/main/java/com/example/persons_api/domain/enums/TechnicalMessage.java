package com.example.persons_api.domain.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum TechnicalMessage {

    INTERNAL_ERROR("500", "Something went wrong, please try again", ""),
    INVALID_REQUEST("400", "Bad Request, please verify data", ""),

    PERSON_ID_REQUIRED("400-1", "Person id is required", "personId"),
    BOOTCAMP_ID_REQUIRED("400-2", "Bootcamp id is required", "bootcampId"),

    PERSON_NOT_FOUND("404-1", "Person not found", "personId"),
    BOOTCAMP_NOT_FOUND("404-2", "Bootcamp not found", "bootcampId"),

    PERSON_ALREADY_ENROLLED("400-3", "Person is already enrolled in this bootcamp", "bootcampId"),
    MAX_BOOTCAMPS_REACHED("400-4", "Person can only be enrolled in 5 bootcamps at the same time", "personId"),
    BOOTCAMP_DATE_OVERLAP("400-5", "Bootcamp dates overlap with an existing enrollment", "bootcampId"),

    BOOTCAMP_SERVICE_ERROR("503-1", "Bootcamp service is unavailable", ""),
    PERSISTENCE_ERROR("503-2", "Persistence service error", "");

    private final String code;
    private final String message;
    private final String param;
}