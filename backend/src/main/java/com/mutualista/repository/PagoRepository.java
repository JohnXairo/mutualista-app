package com.mutualista.repository;

import com.mutualista.domain.Pago;
import com.mutualista.domain.enums.EstadoPago;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Long> {
    List<Pago> findByPolizaId(Long polizaId);
    @Query("SELECT p FROM Pago p WHERE " +
           "(:polizaId IS NULL OR p.poliza.id = :polizaId) " +
           "AND (:estado IS NULL OR p.estado = :estado)")
    Page<Pago> buscarPagos(@Param("polizaId") Long polizaId,
                            @Param("estado") EstadoPago estado,
                            Pageable pageable);
    @Query("SELECT SUM(p.monto) FROM Pago p WHERE p.estado = 'PAGADO'")
    BigDecimal sumMontoRecaudado();
    long countByEstado(EstadoPago estado);
}
