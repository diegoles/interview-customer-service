/**
 *
 */
package com.diaz.edgar.service.customer.client.application.usecase;

import java.util.Optional;
import com.diaz.edgar.service.customer.client.application.exception.ClientNotFoundException;
import com.diaz.edgar.service.customer.client.domain.model.ClientModel;
import com.diaz.edgar.service.customer.client.domain.port.in.DeleteLogicUseCase;
import com.diaz.edgar.service.customer.client.domain.port.out.ClientRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class DeleteLogicUseCaseImpl implements DeleteLogicUseCase {

    private final ClientRepositoryPort clientRepositoryPort;

    @Override
    public ClientModel deleteLogic(String id) {
        Optional<ClientModel> byId = clientRepositoryPort.findById(id);
        if (byId.isEmpty()) {
            throw new ClientNotFoundException("Client not found");
        }

        ClientModel clientModel = byId.get();
        clientModel.setStatus(Boolean.FALSE);
        return clientRepositoryPort.deleteLogic(id, clientModel);
    }

}
