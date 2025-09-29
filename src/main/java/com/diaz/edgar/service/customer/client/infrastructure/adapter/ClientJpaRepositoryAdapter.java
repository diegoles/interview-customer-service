/**
 *
 */
package com.diaz.edgar.service.customer.client.infrastructure.adapter;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import com.diaz.edgar.service.customer.client.domain.model.ClientModel;
import com.diaz.edgar.service.customer.client.domain.port.out.ClientRepositoryPort;
import com.diaz.edgar.service.customer.client.infrastructure.entity.ClientEntity;
import com.diaz.edgar.service.customer.client.infrastructure.repository.ClientJpaRepository;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@Component
@RequiredArgsConstructor
public class ClientJpaRepositoryAdapter implements ClientRepositoryPort {

    private final ClientMapper mapper;
    private final ClientJpaRepository jpaRepository;

    @Transactional
    @Override
    public ClientModel save(ClientModel request) {
        ClientEntity entity = mapper.fromModelToEntity(request);
        ClientEntity saved = jpaRepository.save(entity);
        return mapper.fromEntityToModel(saved);
    }

    @Transactional(readOnly = true)
    @Override
    public List<ClientModel> findAll() {
        List<ClientEntity> all = jpaRepository.findAll();
        return all.stream().map(mapper::fromEntityToModel).toList();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<ClientModel> findById(String id) {
        final Optional<ClientEntity> findById = jpaRepository.findById(id);
        if (findById.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(mapper.fromEntityToModel(findById.get()));
    }

    @Transactional
    @Override
    public ClientModel edit(ClientModel request) {
        ClientEntity entity = mapper.fromModelToEntity(request);
        ClientEntity saved = jpaRepository.save(entity);
        return mapper.fromEntityToModel(saved);
    }

    @Transactional
    @Override
    public ClientModel deleteLogic(String id, ClientModel request) {
        ClientEntity entity = mapper.fromModelToEntity(request);
        ClientEntity saved = jpaRepository.save(entity);
        return mapper.fromEntityToModel(saved);
    }

    @Override
    public Optional<ClientModel> findByName(String name) {
        Optional<ClientEntity> byName = jpaRepository.findByName(name);
        if (byName.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(mapper.fromEntityToModel(byName.get()));
    }

}
