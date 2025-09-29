/**
 * 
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
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/clientes")
public class ClientController {

  private final SearchService searchService;
  private final PersistService persistService;

  @PostMapping()
  public ResponseEntity<ClientModel> create(@RequestBody ClientModel model,
      BindingResult bindingResult) {
    handleError(bindingResult);
    ClientModel created = persistService.save(model);
    return ResponseEntity.created(URI.create("/find/".concat(created.getId()))).build();
  }

  @GetMapping("/all")
  public ResponseEntity<List<ClientModel>> findAll() {
    List<ClientModel> findAll = searchService.findAll();
    return ResponseEntity.ok(findAll);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ClientModel> findById(@PathVariable(name = "id") String id) {
    Optional<ClientModel> findById = searchService.findById(id);
    return ResponseEntity.ok(findById.orElse(null));
  }

  @PutMapping("/{id}")
  public ResponseEntity<ClientModel> editById(@PathVariable(name = "id") String id,
      @RequestBody ClientModel request, BindingResult bindingResult) {
    handleError(bindingResult);
    ClientModel edit = persistService.edit(id, request);
    return ResponseEntity.ok(edit);
  }

  @PutMapping("/delete/{id}")
  public ResponseEntity<ClientModel> deleteByIdLogic(@PathVariable(name = "id") String id) {
    ClientModel edit = persistService.deleteLogic(id);
    return ResponseEntity.ok(edit);
  }

  @GetMapping("/name/{name}")
  public ResponseEntity<ClientModel> findByName(@PathVariable(name = "name") String name) {
    return ResponseEntity.ok(searchService.findByName(name));
  }

  private void handleError(BindingResult bindingResult) {
    if (bindingResult.hasErrors()) {
      Map<String, String> errors = new HashMap<>();
      bindingResult.getFieldErrors().stream()
          .forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));

      throw new ClientValidationException(errors);
    }
  }


}

