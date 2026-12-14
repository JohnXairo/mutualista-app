package com.mutualista.controller;

import com.mutualista.domain.enums.EstadoPago;
import com.mutualista.dto.PagoDto;
import com.mutualista.service.PagoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pagos")
@RequiredArgsConstructor
public class PagoController {

    private final PagoService pagoService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','ASESOR')")
    public ResponseEntity<PagoDto.Response> registrar(@Valid @RequestBody PagoDto.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pagoService.registrar(request));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','ASESOR','SOCIO')")
    public ResponseEntity<PagoDto.Response> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(pagoService.obtener(id));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','ASESOR')")
    public ResponseEntity<Page<PagoDto.Response>> listar(
            @RequestParam(required = false) Long polizaId,
            @RequestParam(required = false) EstadoPago estado,
            Pageable pageable) {
        return ResponseEntity.ok(pagoService.listar(polizaId, estado, pageable));
    }
}
