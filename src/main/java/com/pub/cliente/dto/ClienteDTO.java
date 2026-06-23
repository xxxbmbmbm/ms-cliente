package com.pub.cliente.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

public class ClienteDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Request {

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100)
        private String nombre;

        @NotBlank(message = "El apellido es obligatorio")
        @Size(max = 100)
        private String apellido;

        @NotBlank(message = "El RUT es obligatorio")
        @Size(max = 12)
        private String rut;

        @Size(max = 20)
        private String telefono;

        @Email(message = "Email inválido")
        @Size(max = 100)
        private String email;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long idCliente;
        private String nombre;
        private String apellido;
        private String rut;
        private String telefono;
        private String email;
        private LocalDateTime fechaRegistro;
    }
}
