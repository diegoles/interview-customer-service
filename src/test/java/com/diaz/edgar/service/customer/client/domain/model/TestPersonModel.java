/**
 *
 */
package com.diaz.edgar.service.customer.client.domain.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * @author Edgar Diaz
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
public class TestPersonModel extends PersonModel {

    /**
     *
     */
    private static final long serialVersionUID = -7265833605466241288L;

}
