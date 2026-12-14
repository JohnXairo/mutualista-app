package com.mutualista.repository;

import com.mutualista.domain.Poliza;
import com.mutualista.domain.enums.EstadoPoliza;
import com.mutualista.domain.enums.TipoPoliza;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PolizaRepository extends JpaRepository<Poliza, Long> {
    Optional<Poliza> findByNumeroPoliza(String numeroPoliza);
    List<Poliza> findBySocioId(Long socioId);
    @Query("SELECT p FROM Poliza p WHERE " +
           "(:socioId IS NULL OR p.socio.id = :socioId) " +
           "AND (:tipo IS NULL OR p.tipoPoliza = :tipo) " +
           "AND (:estado IS NULL OR p.estado = :estado)")
    Page<Poliza> buscarPolizas(@Param("socioId") Long socioId,
                                @Param("tipo") TipoPoliza tipo,
                                @Param("estado") EstadoPoliza estado,
                                Pageable pageable);
    long countByEstado(EstadoPoliza estado);
}
