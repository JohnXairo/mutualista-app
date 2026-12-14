package com.mutualista.service;

import com.mutualista.domain.Pago;
import com.mutualista.domain.Poliza;
import com.mutualista.domain.enums.EstadoPago;
import com.mutualista.dto.PagoDto;
import com.mutualista.exception.ResourceNotFoundException;
import com.mutualista.repository.PagoRepository;
import com.mutualista.repository.PolizaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicLong;

@Service
@RequiredArgsConstructor
public class PagoService {

    private final PagoRepository pagoRepository;
    private final PolizaRepository polizaRepository;
    private static final AtomicLong counter = new AtomicLong(1000);

    @Transactional
    public PagoDto.Response registrar(PagoDto.Request request) {
        Poliza poliza = polizaRepository.findById(request.getPolizaId())
                .orElseThrow(() -> new ResourceNotFoundException("Poliza", request.getPolizaId()));
        String numeroRecibo = "REC-" + String.format("%08d", counter.getAndIncrement());
        Pago pago = Pago.builder()
                .numeroRecibo(numeroRecibo)
                .poliza(poliza)
                .monto(request.getMonto())
                .fechaPago(request.getFechaPago())
                .fechaVencimiento(request.getFechaVencimiento())
                .metodoPago(request.getMetodoPago())
                .estado(EstadoPago.PAGADO)
                .referencia(request.getReferencia())
                .build();
        return toResponse(pagoRepository.save(pago));
    }

    public PagoDto.Response obtener(Long id) {
        return toResponse(findOrThrow(id));
    }

    public Page<PagoDto.Response> listar(Long polizaId, EstadoPago estado, Pageable pageable) {
        return pagoRepository.buscarPagos(polizaId, estado, pageable).map(this::toResponse);
    }

    private Pago findOrThrow(Long id) {
        return pagoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pago", id));
    }

    public PagoDto.Response toResponse(Pago p) {
        return PagoDto.Response.builder()
                .id(p.getId())
                .numeroRecibo(p.getNumeroRecibo())
                .polizaId(p.getPoliza().getId())
                .numeroPoliza(p.getPoliza().getNumeroPoliza())
                .nombreSocio(p.getPoliza().getSocio().getNombres() + " " + p.getPoliza().getSocio().getApellidos())
                .monto(p.getMonto())
                .fechaPago(p.getFechaPago())
                .fechaVencimiento(p.getFechaVencimiento())
                .metodoPago(p.getMetodoPago())
                .estado(p.getEstado())
                .referencia(p.getReferencia())
                .createdAt(p.getCreatedAt())
                .build();
    }
}
