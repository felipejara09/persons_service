package com.example.persons_api.infrastructure.entrypoints;

import com.example.persons_api.infrastructure.entrypoints.dto.EnrollmentDTO;
import com.example.persons_api.infrastructure.entrypoints.dto.RegisterEnrollmentCommandDTO;
import com.example.persons_api.infrastructure.entrypoints.handler.PersonHandlerImpl;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;


import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/api/v1/enrollments",
                    method = org.springframework.web.bind.annotation.RequestMethod.POST,
                    beanClass = PersonHandlerImpl.class,
                    beanMethod = "enrollPerson",
                    operation = @Operation(
                            operationId = "enrollPerson",
                            summary = "Enroll a person in a bootcamp",
                            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                                    required = true,
                                    content = @Content(schema = @Schema(implementation = RegisterEnrollmentCommandDTO.class))
                            ),
                            responses = {
                                    @ApiResponse(responseCode = "201", description = "Enrollment created",
                                            content = @Content(schema = @Schema(implementation = EnrollmentDTO.class))),
                                    @ApiResponse(responseCode = "400", description = "Invalid request"),
                                    @ApiResponse(responseCode = "404", description = "Person or bootcamp not found"),
                                    @ApiResponse(responseCode = "503", description = "External service unavailable")
                            }
                    )
            ),
            @RouterOperation(
                    path = "/api/v1/persons/{personId}/enrollments",
                    method = org.springframework.web.bind.annotation.RequestMethod.GET,
                    beanClass = PersonHandlerImpl.class,
                    beanMethod = "findEnrollmentsByPersonId",
                    operation = @Operation(
                            operationId = "findEnrollmentsByPersonId",
                            summary = "Get all enrollments by person id",
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "Enrollments retrieved"),
                                    @ApiResponse(responseCode = "404", description = "Person not found")
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> routerFunction(PersonHandlerImpl handler) {
        return route()
                .POST("/api/v1/enrollments", handler::enrollPerson)
                .GET("/api/v1/persons/{personId}/enrollments", handler::findEnrollmentsByPersonId)
                .build();
    }
}
