package com.example.persons_api.domain.spi;

import com.example.persons_api.domain.model.BootcampInfo;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface BootcampGatewayPort {
    Mono<BootcampInfo> findById(UUID bootcampId);
}
