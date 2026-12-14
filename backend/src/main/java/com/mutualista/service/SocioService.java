package com.mutualista.service;

import com.mutualista.domain.Socio;
import com.mutualista.domain.enums.EstadoSocio;
import com.mutualista.dto.SocioDto;
import com.mutualista.exception.BusinessException;
import com.mutualista.exception.ResourceNotFoundException;
import com.mutualista.repository.SocioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicLong;

@Service
@RequiredArgsConstructor
public class SocioService {

    private final SocioRepository socioRepository;
    private static final AtomicLong counter = new AtomicLong(1000);

    @Transactional
    public SocioDto.Response crear(SocioDto.Request request) {
        if (socioRepository.existsByNumeroDocumento(request.getNumeroDocumento()))
            throw new BusinessException("Ya existe un socio con el documento: " + request.getNumeroDocumento());
        if (request.getEmail() != null && socioRepository.existsByEmail(request.getEmail()))
            throw new BusinessException("Ya existe un socio con el email: " + request.getEmail());

        String numeroSocio = "SOC-" + String.format("%06d", counter.getAndIncrement());
        Socio socio = Socio.builder()
                .numeroSocio(numeroSocio)
                .tipoDocumento(request.getTipoDocumento())
                .numeroDocumento(request.getNumeroDocumento())
                .nombres(request.getNombres())
                .apellidos(request.getApellidos())
                .fechaNacimiento(request.getFechaNacimiento())
                .email(request.getEmail())
                .telefono(request.getTelefono())
                .direccion(request.getDireccion())
                .ciudad(request.getCiudad())
                .build();
        return toResponse(socioRepository.save(socio));
    }

    public SocioDto.Response obtener(Long id) {
        return toResponse(findOrThrow(id));
    }

    public Page<SocioDto.Response> listar(String nombre, EstadoSocio estado, Pageable pageable) {
        return socioRepository.buscarSocios(nombre, estado, pageable).map(this::toResponse);
    }

    @Transactional
    public SocioDto.Response actualizar(Long id, SocioDto.Request request) {
        Socio socio = findOrThrow(id);
        socio.setTipoDocumento(request.getTipoDocumento());
        socio.setNumeroDocumento(request.getNumeroDocumento());
        socio.setNombres(request.getNombres());
        socio.setApellidos(request.getApellidos());
        socio.setFechaNacimiento(request.getFechaNacimiento());
        socio.setEmail(request.getEmail());
        socio.setTelefono(request.getTelefono());
        socio.setDireccion(request.getDireccion());
        socio.setCiudad(request.getCiudad());
        return toResponse(socioRepository.save(socio));
    }

    @Transactional
    public SocioDto.Response cambiarEstado(Long id, EstadoSocio nuevoEstado) {
        Socio socio = findOrThrow(id);
        socio.setEstado(nuevoEstado);
        return toResponse(socioRepository.save(socio));
    }

    private Socio findOrThrow(Long id) {
        return socioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Socio", id));
    }

    public SocioDto.Response toResponse(Socio s) {
        return SocioDto.Response.builder()
                .id(s.getId())
                .numeroSocio(s.getNumeroSocio())
                .tipoDocumento(s.getTipoDocumento())
                .numeroDocumento(s.getNumeroDocumento())
                .nombres(s.getNombres())
                .apellidos(s.getApellidos())
                .fechaNacimiento(s.getFechaNacimiento())
                .email(s.getEmail())
                .telefono(s.getTelefono())
                .direccion(s.getDireccion())
                .ciudad(s.getCiudad())
                .estado(s.getEstado())
                .createdAt(s.getCreatedAt())
                .build();
    }
}
