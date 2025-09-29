/**
 * 
 */
package com.diaz.edgar.service.customer.client.domain.model;

import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * @author Edgar Diaz
 */
@Data
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ClientModel extends PersonModel implements Serializable {

  /**
   * 
   */
  private static final long serialVersionUID = -6223779906008471664L;

  private String clientId;
  private String password;
  private Boolean status;

}
