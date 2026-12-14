package com.mutualista.dto;

import com.mutualista.domain.enums.EstadoSiniestro;
import com.mutualista.domain.enums.TipoSiniestro;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class SiniestroDto {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Request {
        @NotNull
        private Long polizaId;
        @NotNull
        private TipoSiniestro tipoSiniestro;
        @NotNull
        private LocalDate fechaOcurrencia;
        @NotBlank @Size(max = 1000)
        private String descripcion;
        @DecimalMin("0.01")
        private BigDecimal montoReclamado;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {
        private Long id;
        private String numeroSiniestro;
        private Long polizaId;
        private String numeroPoliza;
        private String nombreSocio;
        private TipoSiniestro tipoSiniestro;
        private LocalDate fechaOcurrencia;
        private LocalDate fechaDenuncia;
        private String descripcion;
        private BigDecimal montoReclamado;
        private BigDecimal montoAprobado;
        private EstadoSiniestro estado;
        private String observaciones;
        private LocalDateTime createdAt;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Resolucion {
        @NotNull
        private EstadoSiniestro estado;
        private BigDecimal montoAprobado;
        @Size(max = 1000)
        private String observaciones;
    }
}
