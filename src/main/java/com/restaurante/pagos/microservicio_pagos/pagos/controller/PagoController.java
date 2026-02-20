package com.restaurante.pagos.microservicio_pagos.pagos.controller;

import com.restaurante.pagos.microservicio_pagos.pagos.dto.PagoCreateDto;
import com.restaurante.pagos.microservicio_pagos.pagos.dto.PagoDto;
import com.restaurante.pagos.microservicio_pagos.pagos.service.PagoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {

    private final PagoService service;
    public PagoController(PagoService service) {
        this.service = service;
    }

    @PostMapping
    public PagoDto crear(@Valid @RequestBody PagoCreateDto dto) {
        return service.crearDesdeDto(dto);
    }

    @GetMapping
    public List<PagoDto> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public PagoDto obtener(@PathVariable Long id) {
        return service.obtener(id);
    }
}
