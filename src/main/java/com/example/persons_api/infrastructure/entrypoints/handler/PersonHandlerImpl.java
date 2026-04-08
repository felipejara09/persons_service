package com.example.persons_api.infrastructure.entrypoints.handler;

import com.example.persons_api.domain.api.PersonServicePort;
import com.example.persons_api.infrastructure.entrypoints.mapper.PersonMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class PersonHandlerImpl {

    private final PersonServicePort personServicePort;
    private final PersonMapper personMapper;

    public Mono<ServerResponse> enrollPerson(ServerRequest request) {
        return request.bodyToMono(com.example.persons_api.infrastructure.entrypoints.dto.RegisterEnrollmentCommandDTO.class)
                .map(personMapper::toCommand)
                .flatMap(personServicePort::enrollPerson)
                .map(personMapper::toDto)
                .flatMap(response -> ServerResponse.status(HttpStatus.CREATED).bodyValue(response));
    }

    public Mono<ServerResponse> findEnrollmentsByPersonId(ServerRequest request) {
        UUID personId = UUID.fromString(request.pathVariable("personId"));

        Flux<?> response = personServicePort.findEnrollmentsByPersonId(personId)
                .map(personMapper::toDto);

        return ServerResponse.ok().body(response, Object.class);
    }
}