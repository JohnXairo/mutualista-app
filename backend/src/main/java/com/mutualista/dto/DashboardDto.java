package com.mutualista.dto;

import lombok.*;
import java.math.BigDecimal;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class DashboardDto {
    private long totalSocios;
    private long sociosActivos;
    private long totalPolizas;
    private long polizasVigentes;
    private long totalSiniestros;
    private long siniestrosPendientes;
    private long totalPagos;
    private BigDecimal montoRecaudado;
}
