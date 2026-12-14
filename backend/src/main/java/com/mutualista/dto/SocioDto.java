package com.mutualista.dto;

import com.mutualista.domain.enums.EstadoSocio;
import com.mutualista.domain.enums.TipoDocumento;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class SocioDto {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Request {
        @NotNull
        private TipoDocumento tipoDocumento;
        @NotBlank @Size(max = 20)
        private String numeroDocumento;
        @NotBlank @Size(max = 100)
        private String nombres;
        @NotBlank @Size(max = 100)
        private String apellidos;
        private LocalDate fechaNacimiento;
        @Email @Size(max = 150)
        private String email;
        @Size(max = 20)
        private String telefono;
        @Size(max = 300)
        private String direccion;
        @Size(max = 100)
        private String ciudad;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {
        private Long id;
        private String numeroSocio;
        private TipoDocumento tipoDocumento;
        private String numeroDocumento;
        private String nombres;
        private String apellidos;
        private LocalDate fechaNacimiento;
        private String email;
        private String telefono;
        private String direccion;
        private String ciudad;
        private EstadoSocio estado;
        private LocalDateTime createdAt;
    }
}
