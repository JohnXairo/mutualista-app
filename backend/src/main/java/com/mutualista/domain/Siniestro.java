package com.mutualista.domain;

import com.mutualista.domain.enums.EstadoSiniestro;
import com.mutualista.domain.enums.TipoSiniestro;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "siniestros")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Siniestro extends BaseEntity {
    @Column(name = "numero_siniestro", unique = true, nullable = false, length = 30)
    private String numeroSiniestro;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "poliza_id", nullable = false)
    private Poliza poliza;
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_siniestro", nullable = false)
    private TipoSiniestro tipoSiniestro;
    @Column(name = "fecha_ocurrencia", nullable = false)
    private LocalDate fechaOcurrencia;
    @Column(name = "fecha_denuncia")
    private LocalDate fechaDenuncia;
    @Column(name = "descripcion", nullable = false, length = 1000)
    private String descripcion;
    @Column(name = "monto_reclamado", precision = 15, scale = 2)
    private BigDecimal montoReclamado;
    @Column(name = "monto_aprobado", precision = 15, scale = 2)
    private BigDecimal montoAprobado;
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    @Builder.Default
    private EstadoSiniestro estado = EstadoSiniestro.PENDIENTE;
    @Column(name = "observaciones", length = 1000)
    private String observaciones;
}
