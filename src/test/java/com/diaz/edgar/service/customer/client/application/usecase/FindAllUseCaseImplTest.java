package com.diaz.edgar.service.customer.client.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import com.diaz.edgar.service.customer.client.application.exception.ClientNotFoundException;
import com.diaz.edgar.service.customer.client.domain.model.ClientModel;
import com.diaz.edgar.service.customer.client.domain.port.out.ClientRepositoryPort;

class FindAllUseCaseImplTest {

    @Mock
    private ClientRepositoryPort clientRepositoryPort;

    @InjectMocks
    private FindAllUseCaseImpl findAllUseCase;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testFindAllClientsSuccess() {
        // Arrange
        ClientModel client1 = ClientModel.builder().id("1").name("Client 1").build();
        ClientModel client2 = ClientModel.builder().id("2").name("Client 2").build();
        List<ClientModel> clients = List.of(client1, client2);

        when(clientRepositoryPort.findAll()).thenReturn(clients);

        // Act
        List<ClientModel> result = findAllUseCase.findAll();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Client 1", result.get(0).getName());
        assertEquals("Client 2", result.get(1).getName());
        verify(clientRepositoryPort).findAll();
    }

    @Test
    void testFindAllClientsNotFound() {
        // Arrange
        when(clientRepositoryPort.findAll()).thenReturn(Collections.emptyList());

        // Act & Assert
        ClientNotFoundException thrown = assertThrows(ClientNotFoundException.class,
            () -> findAllUseCase.findAll(), "Expected findAll() to throw, but it didn't");

        assertEquals("Clients not found", thrown.getMessage());
        verify(clientRepositoryPort).findAll();
    }

}
