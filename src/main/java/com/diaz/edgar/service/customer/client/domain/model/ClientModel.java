/**
 * Paquete que contiene los modelos de dominio para el servicio de clientes.
 * Estos modelos representan las entidades de negocio y sus relaciones.
 */
package com.diaz.edgar.service.customer.client.domain.model;

import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * Clase que representa el modelo de dominio para un Cliente.
 * Extiende de PersonModel para heredar atributos comunes de persona
 * y agrega propiedades específicas de cliente.
 *
 * @author Edgar Diaz
 * @version 1.0
 */
@Data
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ClientModel extends PersonModel implements Serializable {

    /**
     * Identificador único para la serialización de la clase.
     */
    private static final long serialVersionUID = -6223779906008471664L;

    /**
     * Identificador único del cliente en el sistema.
     */

    private String clientId;
    /**
     * Contraseña del cliente para autenticación.
     */
    private String password;
    
    /**
     * Estado actual del cliente (activo/inactivo).
     * true: cliente activo
     * false: cliente inactivo
     */
    private Boolean status;

}
