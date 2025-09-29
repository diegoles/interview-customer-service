/**
 *
 */
package com.diaz.edgar.service.customer.client.domain.port.in;

import java.util.Optional;
import com.diaz.edgar.service.customer.client.domain.model.ClientModel;

/**
 * @author Edgar Diaz
 */
public interface FindByIdUseCase {

    /**
     * @param id
     * @return
     */
    Optional<ClientModel> findById(String id);
}
