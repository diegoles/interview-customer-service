/**
 *
 */
package com.diaz.edgar.service.customer.client.application.usecase;

import java.util.Optional;
import com.diaz.edgar.service.customer.client.application.exception.ClientNotFoundException;
import com.diaz.edgar.service.customer.client.domain.model.ClientModel;
import com.diaz.edgar.service.customer.client.domain.port.in.FindByIdUseCase;
import com.diaz.edgar.service.customer.client.domain.port.out.ClientRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class FindByIdUseCaseImpl implements FindByIdUseCase {

    private final ClientRepositoryPort clientRepositoryPort;

    @Override
    public Optional<ClientModel> findById(String id) {
        Optional<ClientModel> findById = clientRepositoryPort.findById(id);
        if (findById.isEmpty()) {
            throw new ClientNotFoundException("Entity not found");
        }
        return findById;
    }

}
