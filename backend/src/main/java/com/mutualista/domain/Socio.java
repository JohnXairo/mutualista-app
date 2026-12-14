package com.mutualista.domain;

import com.mutualista.domain.enums.EstadoSocio;
import com.mutualista.domain.enums.TipoDocumento;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "socios")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Socio extends BaseEntity {
    @Column(name = "numero_socio", unique = true, nullable = false, length = 20)
    private String numeroSocio;
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_documento", nullable = false)
    private TipoDocumento tipoDocumento;
    @Column(name = "numero_documento", unique = true, nullable = false, length = 20)
    private String numeroDocumento;
    @Column(name = "nombres", nullable = false, length = 100)
    private String nombres;
    @Column(name = "apellidos", nullable = false, length = 100)
    private String apellidos;
    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;
    @Column(name = "email", unique = true, length = 150)
    private String email;
    @Column(name = "telefono", length = 20)
    private String telefono;
    @Column(name = "direccion", length = 300)
    private String direccion;
    @Column(name = "ciudad", length = 100)
    private String ciudad;
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    @Builder.Default
    private EstadoSocio estado = EstadoSocio.ACTIVO;
    @OneToMany(mappedBy = "socio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<Poliza> polizas = new ArrayList<>();
    @OneToOne(mappedBy = "socio", cascade = CascadeType.ALL)
    private Usuario usuario;
}
