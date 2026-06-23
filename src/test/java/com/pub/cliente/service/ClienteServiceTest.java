package com.pub.cliente.service;

import com.pub.cliente.dto.ClienteDTO;
import com.pub.cliente.model.Cliente;
import com.pub.cliente.repository.ClienteRepository;
import net.datafaker.Faker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/**
 * Pruebas unitarias de ClienteService usando JUnit 5 + Mockito.
 * Los datos de prueba se generan dinámicamente con Datafaker.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("ClienteService - pruebas unitarias")
class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteService clienteService;

    private final Faker faker = new Faker();

    private ClienteDTO.Request requestDePrueba;
    private Cliente clienteDePrueba;

    @BeforeEach
    void setUp() {
        String nombre = faker.name().firstName();
        String apellido = faker.name().lastName();
        String rut = faker.idNumber().valid();
        String telefono = faker.phoneNumber().cellPhone();
        String email = faker.internet().emailAddress();

        requestDePrueba = ClienteDTO.Request.builder()
                .nombre(nombre)
                .apellido(apellido)
                .rut(rut)
                .telefono(telefono)
                .email(email)
                .build();

        clienteDePrueba = Cliente.builder()
                .idCliente(1L)
                .nombre(nombre)
                .apellido(apellido)
                .rut(rut)
                .telefono(telefono)
                .email(email)
                .build();
    }

    @Test
    @DisplayName("Debe crear un cliente cuando el RUT no existe")
    void crear_DeberiaGuardarCliente_CuandoRutNoExiste() {
        when(clienteRepository.existsByRut(requestDePrueba.getRut())).thenReturn(false);
        when(clienteRepository.save(any(Cliente.class))).thenReturn(clienteDePrueba);

        ClienteDTO.Response respuesta = clienteService.crear(requestDePrueba);

        assertThat(respuesta).isNotNull();
        assertThat(respuesta.getNombre()).isEqualTo(requestDePrueba.getNombre());
        assertThat(respuesta.getRut()).isEqualTo(requestDePrueba.getRut());
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando el RUT ya existe")
    void crear_DeberiaLanzarExcepcion_CuandoRutYaExiste() {
        when(clienteRepository.existsByRut(requestDePrueba.getRut())).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> clienteService.crear(requestDePrueba));
    }

    @Test
    @DisplayName("Debe retornar el cliente cuando el ID existe")
    void obtenerPorId_DeberiaRetornarCliente_CuandoExiste() {
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(clienteDePrueba));

        ClienteDTO.Response respuesta = clienteService.obtenerPorId(1L);

        assertThat(respuesta.getIdCliente()).isEqualTo(1L);
        assertThat(respuesta.getEmail()).isEqualTo(clienteDePrueba.getEmail());
    }

    @Test
    @DisplayName("Debe listar todos los clientes registrados")
    void listarTodos_DeberiaRetornarListaDeClientes() {
        when(clienteRepository.findAll()).thenReturn(List.of(clienteDePrueba));

        List<ClienteDTO.Response> resultado = clienteService.listarTodos();

        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).getNombre()).isEqualTo(clienteDePrueba.getNombre());
    }
}
