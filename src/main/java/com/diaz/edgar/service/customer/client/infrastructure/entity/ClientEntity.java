/**
 *
 */
package com.diaz.edgar.service.customer.client.infrastructure.entity;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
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
@Entity
@Table(name = "clients")
public class ClientEntity extends PersonEntity implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = -8819572196467623720L;

    @Column(nullable = false, unique = true)
    private String clientId;
    private String password;

    @Column(name = "status", nullable = false)
    private Boolean status;

}
