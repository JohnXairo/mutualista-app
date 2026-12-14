package com.mutualista.controller;

import com.mutualista.domain.enums.EstadoPoliza;
import com.mutualista.domain.enums.TipoPoliza;
import com.mutualista.dto.PolizaDto;
import com.mutualista.service.PolizaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/polizas")
@RequiredArgsConstructor
public class PolizaController {

    private final PolizaService polizaService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','ASESOR')")
    public ResponseEntity<PolizaDto.Response> crear(@Valid @RequestBody PolizaDto.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(polizaService.crear(request));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','ASESOR','SOCIO')")
    public ResponseEntity<PolizaDto.Response> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(polizaService.obtener(id));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','ASESOR','SOCIO')")
    public ResponseEntity<Page<PolizaDto.Response>> listar(
            @RequestParam(required = false) Long socioId,
            @RequestParam(required = false) TipoPoliza tipo,
            @RequestParam(required = false) EstadoPoliza estado,
            Pageable pageable) {
        return ResponseEntity.ok(polizaService.listar(socioId, tipo, estado, pageable));
    }

    @PatchMapping("/{id}/estado")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PolizaDto.Response> cambiarEstado(@PathVariable Long id,
                                                             @RequestParam EstadoPoliza estado) {
        return ResponseEntity.ok(polizaService.cambiarEstado(id, estado));
    }
}
