package com.diaz.edgar.service.customer.client.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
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

class EditUseCaseImplTest {

    @Mock
    private ClientRepositoryPort clientRepositoryPort;

    @InjectMocks
    private EditUseCaseImpl editUseCase;

    private ClientModel existingClient;
    private ClientModel updateRequest;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        existingClient = ClientModel.builder().id("1").name("Old Name").address("Old Address")
            .genre("Old Genre").password("Old Password").phone("Old Phone").status(true).build();

        updateRequest = ClientModel.builder().name("New Name").address("New Address").genre("New Genre")
            .password("New Password").phone("New Phone").status(false).build();
    }

    @Test
    void testEditClientSuccess() {
        when(clientRepositoryPort.findById(anyString())).thenReturn(Optional.of(existingClient));
        when(clientRepositoryPort.edit(any(ClientModel.class))).thenReturn(updateRequest);

        ClientModel updatedClient = editUseCase.edit("1", updateRequest);

        assertEquals("New Name", updatedClient.getName());
        assertEquals("New Address", updatedClient.getAddress());
        assertEquals("New Genre", updatedClient.getGenre());
        assertEquals("New Password", updatedClient.getPassword());
        assertEquals("New Phone", updatedClient.getPhone());
        assertFalse(updatedClient.getStatus());

        verify(clientRepositoryPort).findById("1");
        verify(clientRepositoryPort).edit(existingClient);
    }

    @Test
    void testEditClientNotFound() {
        when(clientRepositoryPort.findById(anyString())).thenReturn(Optional.empty());

        ClientNotFoundException thrown = assertThrows(ClientNotFoundException.class,
            () -> editUseCase.edit("1", updateRequest), "Expected edit() to throw, but it didn't");

        assertEquals("Client not found", thrown.getMessage());
        verify(clientRepositoryPort).findById("1");
    }

}
