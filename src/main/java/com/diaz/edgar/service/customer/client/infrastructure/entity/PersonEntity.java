/**
 *
 */
package com.diaz.edgar.service.customer.client.infrastructure.entity;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

/**
 * @author Edgar Diaz
 */
@Getter
@Setter
@EqualsAndHashCode
@SuperBuilder
@NoArgsConstructor
@MappedSuperclass
public abstract class PersonEntity implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = -2736853926273338165L;

    @Id
    private String id;

    @Column(nullable = false, unique = true)
    private String name;
    private String genre;
    private Integer age;

    @Column(nullable = false, unique = true)
    private String dni;
    private String address;
    private String phone;


}
