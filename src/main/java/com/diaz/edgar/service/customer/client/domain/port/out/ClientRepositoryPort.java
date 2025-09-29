/**
 * 
 */
package com.diaz.edgar.service.customer.client.domain.port.out;

import java.util.List;
import java.util.Optional;
import com.diaz.edgar.service.customer.client.domain.model.ClientModel;

/**
 * @author Edgar Diaz
 */
public interface ClientRepositoryPort {

  /**
   * @param request
   * @return
   */
  ClientModel save(ClientModel request);

  /**
   * @return
   */
  List<ClientModel> findAll();

  /**
   * @param id
   * @return
   */
  Optional<ClientModel> findById(String id);

  /**
   * @param request
   * @return
   */
  ClientModel edit(ClientModel request);

  /**
   * @param id
   * @return
   */
  ClientModel deleteLogic(String id, ClientModel request);


  /**
   * @param name
   * @return
   */
  Optional<ClientModel> findByName(String name);
}
