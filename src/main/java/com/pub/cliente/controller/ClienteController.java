package com.pub.cliente.controller;

import com.pub.cliente.dto.ClienteDTO;
import com.pub.cliente.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
@Tag(name = "Clientes", description = "Todas las operaciones relacionadas a los clientes y su base de datos.")
public class ClienteController {

    private final ClienteService clienteService;

    @GetMapping
    @Operation(summary = "Listar clientes", description = "Enlista todos los clientes.")
    public ResponseEntity<CollectionModel<EntityModel<ClienteDTO.Response>>> listarTodos() {
        List<EntityModel<ClienteDTO.Response>> clientes = clienteService.listarTodos()
                .stream()
                .map(this::toModel)
                .collect(Collectors.toList());

        Link selfLink = linkTo(methodOn(ClienteController.class).listarTodos()).withSelfRel();
        return ResponseEntity.ok(CollectionModel.of(clientes, selfLink));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Cliente por id", description = "Busca la informacion del cliente segun su numero de ID.")
    public ResponseEntity<EntityModel<ClienteDTO.Response>> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(toModel(clienteService.obtenerPorId(id)));
    }

    private EntityModel<ClienteDTO.Response> toModel(ClienteDTO.Response cliente) {
        return EntityModel.of(cliente,
                linkTo(methodOn(ClienteController.class).obtenerPorId(cliente.getIdCliente())).withSelfRel(),
                linkTo(methodOn(ClienteController.class).listarTodos()).withRel("clientes"));
    }

    @GetMapping("/rut/{rut}")
    @Operation(summary = "Cliente por RUT", description = "Busca la informacion del cliente segun su RUT.")
    public ResponseEntity<ClienteDTO.Response> obtenerPorRut(@PathVariable String rut) {
        return ResponseEntity.ok(clienteService.obtenerPorRut(rut));
    }

    @GetMapping("/{id}/existe")
    @Operation(summary = "Cliente existe", description = "Valida si un cliente existe segun su ID.")
    public ResponseEntity<Boolean> existePorId(@PathVariable Long id) {
        return ResponseEntity.ok(clienteService.existePorId(id));
    }

    @PostMapping
    @Operation(summary = "Añadir cliente", description = "Segun corresponda el formato JSON, añade un cliente.")
    public ResponseEntity<ClienteDTO.Response> crear(@Valid @RequestBody ClienteDTO.Request dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.crear(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar datos del cliente por ID", description = "Actualiza la informacion del cliente segun su ID.")
    public ResponseEntity<ClienteDTO.Response> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ClienteDTO.Request dto) {
        return ResponseEntity.ok(clienteService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar cliente por ID", description = "Elimina a un cliente segun su ID.")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        clienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
