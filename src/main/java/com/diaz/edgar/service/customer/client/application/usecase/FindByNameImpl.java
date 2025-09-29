/**
 *
 */
package com.diaz.edgar.service.customer.client.application.usecase;

import java.util.Optional;
import com.diaz.edgar.service.customer.client.application.exception.ClientNotFoundException;
import com.diaz.edgar.service.customer.client.domain.model.ClientModel;
import com.diaz.edgar.service.customer.client.domain.port.in.FindByName;
import com.diaz.edgar.service.customer.client.domain.port.out.ClientRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class FindByNameImpl implements FindByName {

    private final ClientRepositoryPort clientRepositoryPort;

    @Override
    public ClientModel findByName(String name) {
        Optional<ClientModel> byName = clientRepositoryPort.findByName(name);
        if (byName.isEmpty()) {
            throw new ClientNotFoundException("Entity not found");
        }
        return byName.get();
    }

}
