package com.example.persons_api.infrastructure.adapters.bootcampadapter;

import com.example.persons_api.domain.enums.TechnicalMessage;
import com.example.persons_api.domain.exceptions.BusinessException;
import com.example.persons_api.domain.exceptions.TechnicalException;
import com.example.persons_api.domain.model.BootcampInfo;
import com.example.persons_api.domain.spi.BootcampGatewayPort;
import com.example.persons_api.infrastructure.adapters.bootcampadapter.dto.BootcampResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RequiredArgsConstructor
public class BootcampRestAdapter implements BootcampGatewayPort {

    private final WebClient bootcampWebClient;

    @Override
    public Mono<BootcampInfo> findById(UUID bootcampId) {
        return bootcampWebClient.get()
                .uri("/api/v1/bootcamps/{id}", bootcampId)
                .retrieve()
                .onStatus(
                        status -> status.value() == HttpStatus.NOT_FOUND.value(),
                        response -> Mono.error(new BusinessException(TechnicalMessage.BOOTCAMP_NOT_FOUND))
                )
                .bodyToMono(BootcampResponseDTO.class)
                .map(dto -> new BootcampInfo(
                        dto.getId(),
                        dto.getName(),
                        dto.getLaunchDate(),
                        dto.getDuration()
                ))
                .onErrorMap(
                        error -> !(error instanceof BusinessException),
                        error -> new TechnicalException(error, TechnicalMessage.BOOTCAMP_SERVICE_ERROR)
                );
    }
}
