package com.mutualista.domain;

import com.mutualista.domain.enums.EstadoPago;
import com.mutualista.domain.enums.MetodoPago;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "pagos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Pago extends BaseEntity {
    @Column(name = "numero_recibo", unique = true, nullable = false, length = 30)
    private String numeroRecibo;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "poliza_id", nullable = false)
    private Poliza poliza;
    @Column(name = "monto", nullable = false, precision = 10, scale = 2)
    private BigDecimal monto;
    @Column(name = "fecha_pago", nullable = false)
    private LocalDate fechaPago;
    @Column(name = "fecha_vencimiento")
    private LocalDate fechaVencimiento;
    @Enumerated(EnumType.STRING)
    @Column(name = "metodo_pago", nullable = false)
    private MetodoPago metodoPago;
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    @Builder.Default
    private EstadoPago estado = EstadoPago.PENDIENTE;
    @Column(name = "referencia", length = 100)
    private String referencia;
}
