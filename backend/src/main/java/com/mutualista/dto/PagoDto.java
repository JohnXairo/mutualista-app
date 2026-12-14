package com.mutualista.dto;

import com.mutualista.domain.enums.EstadoPago;
import com.mutualista.domain.enums.MetodoPago;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class PagoDto {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Request {
        @NotNull
        private Long polizaId;
        @NotNull @DecimalMin("0.01")
        private BigDecimal monto;
        @NotNull
        private LocalDate fechaPago;
        private LocalDate fechaVencimiento;
        @NotNull
        private MetodoPago metodoPago;
        @Size(max = 100)
        private String referencia;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {
        private Long id;
        private String numeroRecibo;
        private Long polizaId;
        private String numeroPoliza;
        private String nombreSocio;
        private BigDecimal monto;
        private LocalDate fechaPago;
        private LocalDate fechaVencimiento;
        private MetodoPago metodoPago;
        private EstadoPago estado;
        private String referencia;
        private LocalDateTime createdAt;
    }
}
