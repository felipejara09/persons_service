package com.example.persons_api.application.config;

import com.example.persons_api.domain.spi.BootcampGatewayPort;
import com.example.persons_api.domain.spi.EnrollmentPersistencePort;
import com.example.persons_api.domain.spi.EnrollmentReportPublisherPort;
import com.example.persons_api.domain.spi.PersonPersistencePort;
import com.example.persons_api.infrastructure.adapters.bootcampadapter.BootcampRestAdapter;
import com.example.persons_api.infrastructure.adapters.persistenceadapter.EnrollmentPersistenceAdapter;
import com.example.persons_api.infrastructure.adapters.persistenceadapter.PersonPersistenceAdapter;
import com.example.persons_api.infrastructure.adapters.persistenceadapter.mapper.EnrollmentEntityMapper;
import com.example.persons_api.infrastructure.adapters.persistenceadapter.mapper.PersonEntityMapper;
import com.example.persons_api.infrastructure.adapters.persistenceadapter.repository.EnrollmentRepository;
import com.example.persons_api.infrastructure.adapters.persistenceadapter.repository.PersonRepository;
import com.example.persons_api.infrastructure.adapters.reportadapter.ReportEnrollmentRestAdapter;
import io.r2dbc.spi.ConnectionFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.r2dbc.connection.R2dbcTransactionManager;
import org.springframework.transaction.reactive.TransactionalOperator;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class AdaptersConfig {

    @Bean
    public PersonPersistencePort personPersistencePort(
            PersonRepository personRepository,
            PersonEntityMapper personEntityMapper
    ) {
        return new PersonPersistenceAdapter(personRepository, personEntityMapper);
    }

    @Bean
    public EnrollmentPersistencePort enrollmentPersistencePort(
            EnrollmentRepository enrollmentRepository,
            EnrollmentEntityMapper enrollmentEntityMapper,
            TransactionalOperator transactionalOperator
    ) {
        return new EnrollmentPersistenceAdapter(
                enrollmentRepository,
                enrollmentEntityMapper,
                transactionalOperator
        );
    }

    @Bean
    public BootcampGatewayPort bootcampGatewayPort(WebClient bootcampWebClient) {
        return new BootcampRestAdapter(bootcampWebClient);
    }

    @Bean
    public EnrollmentReportPublisherPort enrollmentReportPublisherPort(
            PersonPersistencePort personPersistencePort,
            WebClient reportWebClient
    ) {
        return new ReportEnrollmentRestAdapter(personPersistencePort, reportWebClient);
    }

    @Bean
    public WebClient bootcampWebClient(
            WebClient.Builder builder,
            @Value("${adapters.bootcamp.base-url}") String baseUrl
    ) {
        return builder.baseUrl(baseUrl).build();
    }

    @Bean
    public WebClient reportWebClient(
            WebClient.Builder builder,
            @Value("${adapters.report.base-url}") String baseUrl
    ) {
        return builder.baseUrl(baseUrl).build();
    }

    @Bean
    public TransactionalOperator transactionalOperator(ConnectionFactory connectionFactory) {
        return TransactionalOperator.create(new R2dbcTransactionManager(connectionFactory));
    }
}