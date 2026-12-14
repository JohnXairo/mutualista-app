package com.mutualista.controller;

import com.mutualista.domain.enums.EstadoSiniestro;
import com.mutualista.dto.SiniestroDto;
import com.mutualista.service.SiniestroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/siniestros")
@RequiredArgsConstructor
public class SiniestroController {

    private final SiniestroService siniestroService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','ASESOR','SOCIO')")
    public ResponseEntity<SiniestroDto.Response> crear(@Valid @RequestBody SiniestroDto.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(siniestroService.crear(request));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','ASESOR','SOCIO')")
    public ResponseEntity<SiniestroDto.Response> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(siniestroService.obtener(id));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','ASESOR')")
    public ResponseEntity<Page<SiniestroDto.Response>> listar(
            @RequestParam(required = false) Long polizaId,
            @RequestParam(required = false) EstadoSiniestro estado,
            Pageable pageable) {
        return ResponseEntity.ok(siniestroService.listar(polizaId, estado, pageable));
    }

    @PatchMapping("/{id}/resolver")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SiniestroDto.Response> resolver(@PathVariable Long id,
                                                           @Valid @RequestBody SiniestroDto.Resolucion resolucion) {
        return ResponseEntity.ok(siniestroService.resolver(id, resolucion));
    }
}
