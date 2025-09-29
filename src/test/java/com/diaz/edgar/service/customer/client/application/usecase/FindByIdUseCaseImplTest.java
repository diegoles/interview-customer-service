package com.diaz.edgar.service.customer.client.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import com.diaz.edgar.service.customer.client.application.exception.ClientNotFoundException;
import com.diaz.edgar.service.customer.client.domain.model.ClientModel;
import com.diaz.edgar.service.customer.client.domain.port.out.ClientRepositoryPort;

class FindByIdUseCaseImplTest {

    @Mock
    private ClientRepositoryPort clientRepositoryPort;

    @InjectMocks
    private FindByIdUseCaseImpl findByIdUseCase;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testFindByIdSuccess() {
        // Arrange
        String id = "1";
        ClientModel client = ClientModel.builder().id(id).name("Client Name").build();
        Optional<ClientModel> clientOptional = Optional.of(client);

        when(clientRepositoryPort.findById(id)).thenReturn(clientOptional);

        // Act
        Optional<ClientModel> result = findByIdUseCase.findById(id);

        // Assert
        assertTrue(result.isPresent(), "Expected client to be present");
        assertEquals(id, result.get().getId(), "Client ID should match");
        assertEquals("Client Name", result.get().getName(), "Client Name should match");
        verify(clientRepositoryPort).findById(id);
    }

    @Test
    void testFindByIdNotFound() {
        // Arrange
        String id = "1";
        when(clientRepositoryPort.findById(id)).thenReturn(Optional.empty());

        // Act & Assert
        ClientNotFoundException thrown = assertThrows(ClientNotFoundException.class,
            () -> findByIdUseCase.findById(id), "Expected findById() to throw, but it didn't");

        assertEquals("Entity not found", thrown.getMessage());
        verify(clientRepositoryPort).findById(id);
    }

}
