/**
 * Paquete que contiene los puertos de salida (interfaces) para la capa de infraestructura.
 * Estos puertos definen las operaciones de acceso a datos que deben ser implementadas
 * por los adaptadores de infraestructura.
 */
package com.diaz.edgar.service.customer.client.domain.port.out;

import java.util.List;
import java.util.Optional;
import com.diaz.edgar.service.customer.client.domain.model.ClientModel;

/**
 * Puerto de salida que define las operaciones de persistencia para la entidad Cliente.
 * Esta interfaz sigue el principio de inversión de dependencias al definir
 * las operaciones que la capa de aplicación necesita, dejando la implementación
 * concreta a la capa de infraestructura.
 *
 * @author Edgar Diaz
 * @version 1.0
 */
public interface ClientRepositoryPort {

    /**
     * Guarda un nuevo cliente en el repositorio.
     *
     * @param request El modelo del cliente a guardar
     * @return El modelo del cliente guardado, incluyendo su ID generado
     * @throws IllegalArgumentException si el modelo proporcionado es nulo
     */
    ClientModel save(ClientModel request);

    /**
     * Obtiene todos los clientes del repositorio.
     *
     * @return Una lista con todos los clientes existentes
     */
    List<ClientModel> findAll();

    /**
     * Busca un cliente por su identificador único.
     *
     * @param id El identificador único del cliente a buscar
     * @return Un Optional que contiene el cliente si se encuentra, o vacío si no existe
     * @throws IllegalArgumentException si el ID proporcionado es nulo o vacío
     */
    Optional<ClientModel> findById(String id);

    /**
     * Actualiza la información de un cliente existente.
     *
     * @param request El modelo del cliente con la información actualizada
     * @return El modelo del cliente actualizado
     * @throws IllegalArgumentException si el modelo proporcionado es nulo o no tiene ID
     * @throws com.diaz.edgar.service.customer.client.application.exception.ClientNotFoundException si no existe un cliente con el ID proporcionado
     */
    ClientModel edit(ClientModel request);

    /**
     * Realiza una eliminación lógica de un cliente cambiando su estado a inactivo.
     *
     * @param id El identificador único del cliente a desactivar
     * @param request El modelo del cliente con los datos actualizados
     * @return El modelo del cliente actualizado con el estado inactivo
     * @throws IllegalArgumentException si el ID es nulo o vacío
     * @throws com.diaz.edgar.service.customer.client.application.exception.ClientNotFoundException si no existe un cliente con el ID proporcionado
     */
    ClientModel deleteLogic(String id, ClientModel request);

    /**
     * Busca un cliente por su nombre exacto.
     *
     * @param name El nombre exacto del cliente a buscar
     * @return Un Optional que contiene el cliente si se encuentra, o vacío si no existe
     * @throws IllegalArgumentException si el nombre proporcionado es nulo o vacío
     */
    Optional<ClientModel> findByName(String name);
}
