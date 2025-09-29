/**
 *
 */
package com.diaz.edgar.service.customer.client.application.usecase;

import java.util.UUID;
import com.diaz.edgar.service.customer.client.domain.model.ClientModel;
import com.diaz.edgar.service.customer.client.domain.port.in.SaveUseCase;
import com.diaz.edgar.service.customer.client.domain.port.out.ClientRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class SaveUseCaseImpl implements SaveUseCase {


    private final ClientRepositoryPort clientRepositoryPort;

    @Override
    public ClientModel save(ClientModel request) {
        request.setId(UUID.randomUUID().toString());
        request.setStatus(Boolean.TRUE);
        return clientRepositoryPort.save(request);
    }


}
