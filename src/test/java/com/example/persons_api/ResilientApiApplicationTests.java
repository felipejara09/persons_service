package com.example.persons_api;

import com.example.persons_api.domain.spi.PersonPersistencePort;
import com.example.persons_api.domain.usecase.PersonUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

@SpringBootTest(classes = ResilientApiApplication.class)
class ResilientApiApplicationTests {

	@MockBean
	private PersonPersistencePort userPersistencePort;

	@Autowired
	private PersonUseCase userUseCase;

	@Test
	void contextLoads() {
	}

}
