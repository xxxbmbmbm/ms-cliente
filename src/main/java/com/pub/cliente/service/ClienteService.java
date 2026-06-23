package com.pub.cliente.service;

import com.pub.cliente.dto.ClienteDTO;
import com.pub.cliente.model.Cliente;
import com.pub.cliente.repository.ClienteRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public List<ClienteDTO.Response> listarTodos() {
        return clienteRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public ClienteDTO.Response obtenerPorId(Long id) {
        return toResponse(buscarPorId(id));
    }

    public ClienteDTO.Response obtenerPorRut(String rut) {
        return toResponse(clienteRepository.findByRut(rut)
                .orElseThrow(() -> new EntityNotFoundException("Cliente con RUT " + rut + " no encontrado")));
    }

    public ClienteDTO.Response crear(ClienteDTO.Request dto) {
        if (clienteRepository.existsByRut(dto.getRut())) {
            throw new IllegalArgumentException("Ya existe un cliente con el RUT: " + dto.getRut());
        }
        Cliente cliente = Cliente.builder()
                .nombre(dto.getNombre())
                .apellido(dto.getApellido())
                .rut(dto.getRut())
                .telefono(dto.getTelefono())
                .email(dto.getEmail())
                .build();
        return toResponse(clienteRepository.save(cliente));
    }

    public ClienteDTO.Response actualizar(Long id, ClienteDTO.Request dto) {
        Cliente cliente = buscarPorId(id);
        if (!cliente.getRut().equals(dto.getRut()) && clienteRepository.existsByRut(dto.getRut())) {
            throw new IllegalArgumentException("Ya existe un cliente con el RUT: " + dto.getRut());
        }
        cliente.setNombre(dto.getNombre());
        cliente.setApellido(dto.getApellido());
        cliente.setRut(dto.getRut());
        cliente.setTelefono(dto.getTelefono());
        cliente.setEmail(dto.getEmail());
        return toResponse(clienteRepository.save(cliente));
    }

    public void eliminar(Long id) {
        buscarPorId(id);
        clienteRepository.deleteById(id);
    }

    public boolean existePorId(Long id) {
        return clienteRepository.existsById(id);
    }

    private Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente con ID " + id + " no encontrado"));
    }

    private ClienteDTO.Response toResponse(Cliente c) {
        return ClienteDTO.Response.builder()
                .idCliente(c.getIdCliente())
                .nombre(c.getNombre())
                .apellido(c.getApellido())
                .rut(c.getRut())
                .telefono(c.getTelefono())
                .email(c.getEmail())
                .fechaRegistro(c.getFechaRegistro())
                .build();
    }
}
