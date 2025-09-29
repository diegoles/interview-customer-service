/**
 *
 */
package com.diaz.edgar.service.customer.client.application.service;

import com.diaz.edgar.service.customer.client.domain.model.ClientModel;
import com.diaz.edgar.service.customer.client.domain.port.in.DeleteLogicUseCase;
import com.diaz.edgar.service.customer.client.domain.port.in.EditUseCase;
import com.diaz.edgar.service.customer.client.domain.port.in.SaveUseCase;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class PersistService implements SaveUseCase, EditUseCase, DeleteLogicUseCase {

    private final SaveUseCase saveUseCase;
    private final EditUseCase editUseCase;
    private final DeleteLogicUseCase deleteLogicUseCase;

    @Override
    public ClientModel deleteLogic(String id) {
        return deleteLogicUseCase.deleteLogic(id);
    }

    @Override
    public ClientModel edit(String id, ClientModel request) {
        return editUseCase.edit(id, request);
    }

    @Override
    public ClientModel save(ClientModel request) {
        return saveUseCase.save(request);
    }

}
