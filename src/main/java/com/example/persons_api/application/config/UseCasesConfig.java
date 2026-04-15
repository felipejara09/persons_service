package com.example.persons_api.application.config;

import com.example.persons_api.domain.api.PersonServicePort;
import com.example.persons_api.domain.spi.BootcampGatewayPort;
import com.example.persons_api.domain.spi.EnrollmentPersistencePort;
import com.example.persons_api.domain.spi.EnrollmentReportPublisherPort;
import com.example.persons_api.domain.spi.PersonPersistencePort;
import com.example.persons_api.domain.usecase.PersonUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class UseCasesConfig {

        @Bean
        public PersonServicePort personServicePort(
                PersonPersistencePort personPersistencePort,
                EnrollmentPersistencePort enrollmentPersistencePort,
                BootcampGatewayPort bootcampGatewayPort,
                EnrollmentReportPublisherPort enrollmentReportPublisherPort
        ) {
                return new PersonUseCase(
                        personPersistencePort,
                        enrollmentPersistencePort,
                        bootcampGatewayPort,
                        enrollmentReportPublisherPort
                );
        }
}
