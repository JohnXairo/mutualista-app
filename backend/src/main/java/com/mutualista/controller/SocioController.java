package com.mutualista.controller;

import com.mutualista.domain.enums.EstadoSocio;
import com.mutualista.dto.SocioDto;
import com.mutualista.service.SocioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/socios")
@RequiredArgsConstructor
public class SocioController {

    private final SocioService socioService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','ASESOR')")
    public ResponseEntity<SocioDto.Response> crear(@Valid @RequestBody SocioDto.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(socioService.crear(request));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','ASESOR','SOCIO')")
    public ResponseEntity<SocioDto.Response> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(socioService.obtener(id));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','ASESOR')")
    public ResponseEntity<Page<SocioDto.Response>> listar(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) EstadoSocio estado,
            Pageable pageable) {
        return ResponseEntity.ok(socioService.listar(nombre, estado, pageable));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','ASESOR')")
    public ResponseEntity<SocioDto.Response> actualizar(@PathVariable Long id,
                                                         @Valid @RequestBody SocioDto.Request request) {
        return ResponseEntity.ok(socioService.actualizar(id, request));
    }

    @PatchMapping("/{id}/estado")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SocioDto.Response> cambiarEstado(@PathVariable Long id,
                                                            @RequestParam EstadoSocio estado) {
        return ResponseEntity.ok(socioService.cambiarEstado(id, estado));
    }
}
