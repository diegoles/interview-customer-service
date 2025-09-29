package com.diaz.edgar.service.customer.client.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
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

class DeleteLogicUseCaseImplTest {

    @Mock
    private ClientRepositoryPort clientRepositoryPort;

    @InjectMocks
    private DeleteLogicUseCaseImpl deleteLogicUseCase;

    private ClientModel clientModel;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        clientModel = ClientModel.builder().id("1").clientId("client123").password("password")
            .status(true).build();
    }

    @Test
    void testDeleteLogic_Success() {
        // Arrange
        when(clientRepositoryPort.findById("1")).thenReturn(Optional.of(clientModel));
        when(clientRepositoryPort.deleteLogic("1", clientModel)).thenReturn(clientModel);

        // Act
        ClientModel result = deleteLogicUseCase.deleteLogic("1");

        // Assert
        assertNotNull(result);
        assertFalse(result.getStatus());
        verify(clientRepositoryPort).findById("1");
        verify(clientRepositoryPort).deleteLogic("1", clientModel);
    }

    @Test
    void testDeleteLogic_ClientNotFound() {
        // Arrange
        when(clientRepositoryPort.findById("1")).thenReturn(Optional.empty());

        // Act & Assert
        ClientNotFoundException exception = assertThrows(ClientNotFoundException.class, () -> {
            deleteLogicUseCase.deleteLogic("1");
        });

        assertEquals("Client not found", exception.getMessage());
        verify(clientRepositoryPort).findById("1");
        verify(clientRepositoryPort, never()).deleteLogic(anyString(), any(ClientModel.class));
    }
}
