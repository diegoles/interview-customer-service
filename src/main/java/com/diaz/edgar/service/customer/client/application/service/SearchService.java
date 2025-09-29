/**
 *
 */
package com.diaz.edgar.service.customer.client.application.service;

import java.util.List;
import java.util.Optional;
import com.diaz.edgar.service.customer.client.domain.model.ClientModel;
import com.diaz.edgar.service.customer.client.domain.port.in.FindAllUseCase;
import com.diaz.edgar.service.customer.client.domain.port.in.FindByIdUseCase;
import com.diaz.edgar.service.customer.client.domain.port.in.FindByName;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class SearchService implements FindAllUseCase, FindByIdUseCase, FindByName {

    private final FindAllUseCase findAllUseCase;
    private final FindByIdUseCase findByIdUseCase;
    private final FindByName findByName;

    @Override
    public Optional<ClientModel> findById(String id) {
        return findByIdUseCase.findById(id);
    }

    @Override
    public List<ClientModel> findAll() {
        return findAllUseCase.findAll();
    }

    @Override
    public ClientModel findByName(String name) {
        return findByName.findByName(name);
    }

}
