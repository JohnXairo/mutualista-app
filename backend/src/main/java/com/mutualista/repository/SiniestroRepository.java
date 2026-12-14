package com.mutualista.repository;

import com.mutualista.domain.Siniestro;
import com.mutualista.domain.enums.EstadoSiniestro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface SiniestroRepository extends JpaRepository<Siniestro, Long> {
    Optional<Siniestro> findByNumeroSiniestro(String numeroSiniestro);
    List<Siniestro> findByPolizaId(Long polizaId);
    @Query("SELECT s FROM Siniestro s WHERE " +
           "(:polizaId IS NULL OR s.poliza.id = :polizaId) " +
           "AND (:estado IS NULL OR s.estado = :estado)")
    Page<Siniestro> buscarSiniestros(@Param("polizaId") Long polizaId,
                                      @Param("estado") EstadoSiniestro estado,
                                      Pageable pageable);
    long countByEstado(EstadoSiniestro estado);
}
