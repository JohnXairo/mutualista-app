package com.mutualista.repository;

import com.mutualista.domain.Socio;
import com.mutualista.domain.enums.EstadoSocio;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface SocioRepository extends JpaRepository<Socio, Long> {
    Optional<Socio> findByNumeroDocumento(String numeroDocumento);
    Optional<Socio> findByEmail(String email);
    Optional<Socio> findByNumeroSocio(String numeroSocio);
    boolean existsByNumeroDocumento(String numeroDocumento);
    boolean existsByEmail(String email);
    @Query("SELECT s FROM Socio s WHERE " +
           "(:nombre IS NULL OR LOWER(s.nombres) LIKE LOWER(CONCAT('%', :nombre, '%')) " +
           "OR LOWER(s.apellidos) LIKE LOWER(CONCAT('%', :nombre, '%'))) " +
           "AND (:estado IS NULL OR s.estado = :estado)")
    Page<Socio> buscarSocios(@Param("nombre") String nombre,
                              @Param("estado") EstadoSocio estado,
                              Pageable pageable);
    long countByEstado(EstadoSocio estado);
}
