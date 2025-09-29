/**
 *
 */
package com.diaz.edgar.service.customer.client.application.usecase;

import java.util.List;
import org.apache.commons.collections4.CollectionUtils;
import com.diaz.edgar.service.customer.client.application.exception.ClientNotFoundException;
import com.diaz.edgar.service.customer.client.domain.model.ClientModel;
import com.diaz.edgar.service.customer.client.domain.port.in.FindAllUseCase;
import com.diaz.edgar.service.customer.client.domain.port.out.ClientRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class FindAllUseCaseImpl implements FindAllUseCase {

    private final ClientRepositoryPort clientRepositoryPort;

    @Override
    public List<ClientModel> findAll() {
        List<ClientModel> findAll = clientRepositoryPort.findAll();
        if (CollectionUtils.isEmpty(findAll)) {
            throw new ClientNotFoundException("Clients not found");
        }
        return findAll;
    }

}
