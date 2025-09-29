package com.diaz.edgar.service.customer.client.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doReturn;

import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import com.diaz.edgar.service.customer.client.domain.model.ClientModel;
import com.diaz.edgar.service.customer.client.domain.port.out.ClientRepositoryPort;

class SaveUseCaseImplTest {

    @Mock
    private ClientRepositoryPort clientRepositoryPort;

    @InjectMocks
    private SaveUseCaseImpl saveUseCase;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSave() {
        // Arrange
        ClientModel request = ClientModel.builder().name("John Doe").address("123 Main St").build();

        String generatedId = UUID.randomUUID().toString();
        ClientModel savedClient = ClientModel.builder().id(generatedId).name("John Doe")
            .address("123 Main St").status(Boolean.TRUE).build();

        doReturn(savedClient).when(clientRepositoryPort).save(request);

        // Act
        ClientModel result = saveUseCase.save(request);

        // Assert
        assertEquals(generatedId, result.getId()); // Test ID is set
        assertEquals(Boolean.TRUE, result.getStatus()); // Test status is set to TRUE
        assertEquals("John Doe", result.getName());
        assertEquals("123 Main St", result.getAddress());
    }

}
