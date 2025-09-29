/**
 *
 */
package com.diaz.edgar.service.customer.client.infrastructure.adapter;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import com.diaz.edgar.service.customer.client.domain.model.ClientModel;
import com.diaz.edgar.service.customer.client.infrastructure.entity.ClientEntity;

/**
 * @author Edgar Diaz
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ClientMapper {

    ClientEntity fromModelToEntity(ClientModel model);

    ClientModel fromEntityToModel(ClientEntity entity);
}
