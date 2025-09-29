/**
 *
 */
package com.diaz.edgar.service.customer.client.domain.port.in;

import com.diaz.edgar.service.customer.client.domain.model.ClientModel;

/**
 * @author Edgar Diaz
 */
public interface EditUseCase {

    /**
     * @param request
     * @return
     */
    ClientModel edit(String id, ClientModel request);

}
