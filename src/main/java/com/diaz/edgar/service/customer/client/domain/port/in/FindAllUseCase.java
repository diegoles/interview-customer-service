/**
 *
 */
package com.diaz.edgar.service.customer.client.domain.port.in;

import java.util.List;
import com.diaz.edgar.service.customer.client.domain.model.ClientModel;

/**
 * @author Edgar Diaz
 */
public interface FindAllUseCase {

    /**
     * @return
     */
    List<ClientModel> findAll();
}
