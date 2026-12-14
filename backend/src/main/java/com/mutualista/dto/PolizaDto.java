package com.mutualista.dto;

import com.mutualista.domain.enums.EstadoPoliza;
import com.mutualista.domain.enums.TipoPoliza;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class PolizaDto {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Request {
        @NotNull
        private Long socioId;
        @NotNull
        private TipoPoliza tipoPoliza;
        @Size(max = 500)
        private String descripcion;
        @NotNull @DecimalMin("0.01")
        private BigDecimal sumaAsegurada;
        @NotNull @DecimalMin("0.01")
        private BigDecimal primaMensual;
        @NotNull
        private LocalDate fechaInicio;
        private LocalDate fechaFin;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {
        private Long id;
        private String numeroPoliza;
        private Long socioId;
        private String nombreSocio;
        private TipoPoliza tipoPoliza;
        private String descripcion;
        private BigDecimal sumaAsegurada;
        private BigDecimal primaMensual;
        private LocalDate fechaInicio;
        private LocalDate fechaFin;
        private EstadoPoliza estado;
        private LocalDateTime createdAt;
    }
}
