package com.mutualista.domain;

import com.mutualista.domain.enums.EstadoPoliza;
import com.mutualista.domain.enums.TipoPoliza;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "polizas")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Poliza extends BaseEntity {
    @Column(name = "numero_poliza", unique = true, nullable = false, length = 30)
    private String numeroPoliza;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "socio_id", nullable = false)
    private Socio socio;
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_poliza", nullable = false)
    private TipoPoliza tipoPoliza;
    @Column(name = "descripcion", length = 500)
    private String descripcion;
    @Column(name = "suma_asegurada", nullable = false, precision = 15, scale = 2)
    private BigDecimal sumaAsegurada;
    @Column(name = "prima_mensual", nullable = false, precision = 10, scale = 2)
    private BigDecimal primaMensual;
    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;
    @Column(name = "fecha_fin")
    private LocalDate fechaFin;
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    @Builder.Default
    private EstadoPoliza estado = EstadoPoliza.VIGENTE;
    @OneToMany(mappedBy = "poliza", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<Siniestro> siniestros = new ArrayList<>();
    @OneToMany(mappedBy = "poliza", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<Pago> pagos = new ArrayList<>();
}
