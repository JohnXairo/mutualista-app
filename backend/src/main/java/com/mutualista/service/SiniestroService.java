package com.mutualista.service;

import com.mutualista.domain.Siniestro;
import com.mutualista.domain.Poliza;
import com.mutualista.domain.enums.EstadoSiniestro;
import com.mutualista.dto.SiniestroDto;
import com.mutualista.exception.ResourceNotFoundException;
import com.mutualista.repository.SiniestroRepository;
import com.mutualista.repository.PolizaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicLong;

@Service
@RequiredArgsConstructor
public class SiniestroService {

    private final SiniestroRepository siniestroRepository;
    private final PolizaRepository polizaRepository;
    private static final AtomicLong counter = new AtomicLong(1000);

    @Transactional
    public SiniestroDto.Response crear(SiniestroDto.Request request) {
        Poliza poliza = polizaRepository.findById(request.getPolizaId())
                .orElseThrow(() -> new ResourceNotFoundException("Poliza", request.getPolizaId()));
        String numeroSiniestro = "SIN-" + String.format("%08d", counter.getAndIncrement());
        Siniestro siniestro = Siniestro.builder()
                .numeroSiniestro(numeroSiniestro)
                .poliza(poliza)
                .tipoSiniestro(request.getTipoSiniestro())
                .fechaOcurrencia(request.getFechaOcurrencia())
                .fechaDenuncia(LocalDate.now())
                .descripcion(request.getDescripcion())
                .montoReclamado(request.getMontoReclamado())
                .build();
        return toResponse(siniestroRepository.save(siniestro));
    }

    public SiniestroDto.Response obtener(Long id) {
        return toResponse(findOrThrow(id));
    }

    public Page<SiniestroDto.Response> listar(Long polizaId, EstadoSiniestro estado, Pageable pageable) {
        return siniestroRepository.buscarSiniestros(polizaId, estado, pageable).map(this::toResponse);
    }

    @Transactional
    public SiniestroDto.Response resolver(Long id, SiniestroDto.Resolucion resolucion) {
        Siniestro siniestro = findOrThrow(id);
        siniestro.setEstado(resolucion.getEstado());
        siniestro.setMontoAprobado(resolucion.getMontoAprobado());
        siniestro.setObservaciones(resolucion.getObservaciones());
        return toResponse(siniestroRepository.save(siniestro));
    }

    private Siniestro findOrThrow(Long id) {
        return siniestroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Siniestro", id));
    }

    public SiniestroDto.Response toResponse(Siniestro s) {
        return SiniestroDto.Response.builder()
                .id(s.getId())
                .numeroSiniestro(s.getNumeroSiniestro())
                .polizaId(s.getPoliza().getId())
                .numeroPoliza(s.getPoliza().getNumeroPoliza())
                .nombreSocio(s.getPoliza().getSocio().getNombres() + " " + s.getPoliza().getSocio().getApellidos())
                .tipoSiniestro(s.getTipoSiniestro())
                .fechaOcurrencia(s.getFechaOcurrencia())
                .fechaDenuncia(s.getFechaDenuncia())
                .descripcion(s.getDescripcion())
                .montoReclamado(s.getMontoReclamado())
                .montoAprobado(s.getMontoAprobado())
                .estado(s.getEstado())
                .observaciones(s.getObservaciones())
                .createdAt(s.getCreatedAt())
                .build();
    }
}
