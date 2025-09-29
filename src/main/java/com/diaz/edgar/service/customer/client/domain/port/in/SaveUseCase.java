/**
 *
 */
package com.diaz.edgar.service.customer.client.domain.port.in;

import com.diaz.edgar.service.customer.client.domain.model.ClientModel;

/**
 * @author Edgar Diaz
 */
public interface SaveUseCase {

    /**
     * @param request
     * @return
     */
    ClientModel save(ClientModel request);
}
