/**
 *
 */
package com.diaz.edgar.service.customer.client.domain.port.in;

import com.diaz.edgar.service.customer.client.domain.model.ClientModel;

/**
 * @author Edgar Diaz
 */
public interface DeleteLogicUseCase {

    /**
     * @param id
     * @return
     */
    ClientModel deleteLogic(String id);
}
