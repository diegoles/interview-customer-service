/**
 *
 */
package com.diaz.edgar.service.customer.client.domain.model;

import java.io.Serializable;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * @author Edgar Diaz
 */
@Data
@SuperBuilder
@NoArgsConstructor
public abstract class PersonModel implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = -5512383242406790561L;

    private String id;
    private String name;
    private String genre;
    private Integer age;
    private String dni;
    private String address;
    private String phone;
}
