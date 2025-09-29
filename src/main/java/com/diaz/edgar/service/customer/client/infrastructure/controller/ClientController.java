/**
 * Controlador REST que maneja las operaciones relacionadas con clientes.
 * Expone endpoints para realizar operaciones CRUD sobre los clientes del sistema.
 */
package com.diaz.edgar.service.customer.client.infrastructure.controller;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.diaz.edgar.service.customer.client.application.exception.ClientValidationException;
import com.diaz.edgar.service.customer.client.application.service.PersistService;
import com.diaz.edgar.service.customer.client.application.service.SearchService;
import com.diaz.edgar.service.customer.client.domain.model.ClientModel;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de clientes.
 * Proporciona endpoints para operaciones CRUD y búsqueda de clientes.
 * 
 * @author Edgar Diaz
 * @version 1.0
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/clientes")
public class ClientController {

    /**
     * Servicio para operaciones de búsqueda de clientes.
     */
    private final SearchService searchService;
    
    /**
     * Servicio para operaciones de persistencia de clientes.
     */
    private final PersistService persistService;

    /**
     * Crea un nuevo cliente en el sistema.
     *
     * @param model El modelo del cliente a crear
     * @param bindingResult Objeto que contiene los resultados de la validación
     * @return ResponseEntity con el cliente creado y código de estado 201 (Created)
     * @throws ClientValidationException si los datos del cliente no son válidos
     */
    @PostMapping()
    public ResponseEntity<ClientModel> create(
            @RequestBody ClientModel model,
            BindingResult bindingResult) {
        handleError(bindingResult);
        ClientModel created = persistService.save(model);
        return ResponseEntity.created(URI.create("/find/".concat(created.getId()))).build();
    }

    /**
     * Obtiene todos los clientes registrados en el sistema.
     *
     * @return ResponseEntity con la lista de clientes y código de estado 200 (OK)
     */
    @GetMapping("/all")
    public ResponseEntity<List<ClientModel>> findAll() {
        List<ClientModel> findAll = searchService.findAll();
        return ResponseEntity.ok(findAll);
    }

    /**
     * Busca un cliente por su identificador único.
     *
     * @param id Identificador único del cliente a buscar
     * @return ResponseEntity con el cliente encontrado y código de estado 200 (OK),
     *         o 404 (Not Found) si no existe un cliente con el ID proporcionado
     */
    @GetMapping("/{id}")
    public ResponseEntity<ClientModel> findById(@PathVariable(name = "id") String id) {
        Optional<ClientModel> findById = searchService.findById(id);
        return ResponseEntity.ok(findById.orElse(null));
    }

    /**
     * Actualiza la información de un cliente existente.
     *
     * @param id Identificador único del cliente a actualizar
     * @param request Modelo con los datos actualizados del cliente
     * @param bindingResult Objeto que contiene los resultados de la validación
     * @return ResponseEntity con el cliente actualizado y código de estado 200 (OK)
     * @throws ClientValidationException si los datos del cliente no son válidos
     */
    @PutMapping("/{id}")
    public ResponseEntity<ClientModel> editById(
            @PathVariable(name = "id") String id,
            @RequestBody ClientModel request, 
            BindingResult bindingResult) {
        handleError(bindingResult);
        ClientModel edit = persistService.edit(id, request);
        return ResponseEntity.ok(edit);
    }

    /**
     * Realiza una eliminación lógica de un cliente cambiando su estado a inactivo.
     *
     * @param id Identificador único del cliente a desactivar
     * @return ResponseEntity con el cliente actualizado y código de estado 200 (OK)
     */
    @PutMapping("/delete/{id}")
    public ResponseEntity<ClientModel> deleteByIdLogic(@PathVariable(name = "id") String id) {
        ClientModel edit = persistService.deleteLogic(id);
        return ResponseEntity.ok(edit);
    }

    /**
     * Busca un cliente por su nombre exacto.
     *
     * @param name Nombre exacto del cliente a buscar
     * @return ResponseEntity con el cliente encontrado y código de estado 200 (OK),
     *         o 404 (Not Found) si no existe un cliente con el nombre proporcionado
     */
    @GetMapping("/name/{name}")
    public ResponseEntity<ClientModel> findByName(@PathVariable(name = "name") String name) {
        return ResponseEntity.ok(searchService.findByName(name));
    }

    /**
     * Maneja los errores de validación y lanza una excepción si existen errores.
     *
     * @param bindingResult Objeto que contiene los resultados de la validación
     * @throws ClientValidationException si se encuentran errores de validación
     */
    private void handleError(BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            bindingResult.getFieldErrors().stream()
                .forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));

            throw new ClientValidationException(errors);
        }
    }


}

