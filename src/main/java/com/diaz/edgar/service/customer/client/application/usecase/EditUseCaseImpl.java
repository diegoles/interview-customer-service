/**
 *
 */
package com.diaz.edgar.service.customer.client.application.usecase;

import java.util.Optional;
import com.diaz.edgar.service.customer.client.application.exception.ClientNotFoundException;
import com.diaz.edgar.service.customer.client.domain.model.ClientModel;
import com.diaz.edgar.service.customer.client.domain.port.in.EditUseCase;
import com.diaz.edgar.service.customer.client.domain.port.out.ClientRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class EditUseCaseImpl implements EditUseCase {

    private final ClientRepositoryPort clientRepositoryPort;

    @Override
    public ClientModel edit(String id, ClientModel request) {
        Optional<ClientModel> byId = clientRepositoryPort.findById(id);
        if (byId.isEmpty()) {
            throw new ClientNotFoundException("Client not found");
        }

        ClientModel clientModel = byId.get();
        clientModel.setAddress(request.getAddress());
        clientModel.setGenre(request.getGenre());
        clientModel.setName(request.getName());
        clientModel.setPassword(request.getPassword());
        clientModel.setPhone(request.getPhone());
        clientModel.setStatus(request.getStatus());
        return clientRepositoryPort.edit(clientModel);
    }

}
