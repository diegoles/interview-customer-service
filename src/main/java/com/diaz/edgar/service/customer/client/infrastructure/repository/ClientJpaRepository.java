/**
 *
 */
package com.diaz.edgar.service.customer.client.infrastructure.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.diaz.edgar.service.customer.client.infrastructure.entity.ClientEntity;

/**
 * @author Edgar Diaz
 */
@Repository
public interface ClientJpaRepository extends JpaRepository<ClientEntity, String> {

    Optional<ClientEntity> findByName(String name);
}
