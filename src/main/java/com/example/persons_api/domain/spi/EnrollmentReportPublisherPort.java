package com.example.persons_api.domain.spi;

import com.example.persons_api.domain.model.Enrollment;

public interface EnrollmentReportPublisherPort {
    void publishEnrollmentCreated(Enrollment enrollment);
}
