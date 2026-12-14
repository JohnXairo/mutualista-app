package com.mutualista.service;

import com.mutualista.domain.Poliza;
import com.mutualista.domain.Socio;
import com.mutualista.domain.enums.EstadoPoliza;
import com.mutualista.domain.enums.TipoPoliza;
import com.mutualista.dto.PolizaDto;
import com.mutualista.exception.ResourceNotFoundException;
import com.mutualista.repository.PolizaRepository;
import com.mutualista.repository.SocioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.concurrent.atomic.AtomicLong;

@Service
@RequiredArgsConstructor
public class PolizaService {

    private final PolizaRepository polizaRepository;
    private final SocioRepository socioRepository;
    private static final AtomicLong counter = new AtomicLong(1000);

    @Transactional
    public PolizaDto.Response crear(PolizaDto.Request request) {
        Socio socio = socioRepository.findById(request.getSocioId())
                .orElseThrow(() -> new ResourceNotFoundException("Socio", request.getSocioId()));
        String numeroPoliza = "POL-" + String.format("%08d", counter.getAndIncrement());
        Poliza poliza = Poliza.builder()
                .numeroPoliza(numeroPoliza)
                .socio(socio)
                .tipoPoliza(request.getTipoPoliza())
                .descripcion(request.getDescripcion())
                .sumaAsegurada(request.getSumaAsegurada())
                .primaMensual(request.getPrimaMensual())
                .fechaInicio(request.getFechaInicio())
                .fechaFin(request.getFechaFin())
                .build();
        return toResponse(polizaRepository.save(poliza));
    }

    public PolizaDto.Response obtener(Long id) {
        return toResponse(findOrThrow(id));
    }

    public Page<PolizaDto.Response> listar(Long socioId, TipoPoliza tipo, EstadoPoliza estado, Pageable pageable) {
        return polizaRepository.buscarPolizas(socioId, tipo, estado, pageable).map(this::toResponse);
    }

    @Transactional
    public PolizaDto.Response cambiarEstado(Long id, EstadoPoliza nuevoEstado) {
        Poliza poliza = findOrThrow(id);
        poliza.setEstado(nuevoEstado);
        return toResponse(polizaRepository.save(poliza));
    }

    private Poliza findOrThrow(Long id) {
        return polizaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Poliza", id));
    }

    public PolizaDto.Response toResponse(Poliza p) {
        return PolizaDto.Response.builder()
                .id(p.getId())
                .numeroPoliza(p.getNumeroPoliza())
                .socioId(p.getSocio().getId())
                .nombreSocio(p.getSocio().getNombres() + " " + p.getSocio().getApellidos())
                .tipoPoliza(p.getTipoPoliza())
                .descripcion(p.getDescripcion())
                .sumaAsegurada(p.getSumaAsegurada())
                .primaMensual(p.getPrimaMensual())
                .fechaInicio(p.getFechaInicio())
                .fechaFin(p.getFechaFin())
                .estado(p.getEstado())
                .createdAt(p.getCreatedAt())
                .build();
    }
}
