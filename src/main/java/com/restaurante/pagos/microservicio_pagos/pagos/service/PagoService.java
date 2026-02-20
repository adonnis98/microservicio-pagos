package com.restaurante.pagos.microservicio_pagos.pagos.service;

import com.restaurante.pagos.microservicio_pagos.pagos.dto.PagoCreateDto;
import com.restaurante.pagos.microservicio_pagos.pagos.dto.PagoDto;
import com.restaurante.pagos.microservicio_pagos.pagos.entity.Pago;
import com.restaurante.pagos.microservicio_pagos.pagos.repository.PagoRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PagoService {

    private final PagoRepository repository;
    private final RestTemplate restTemplate;

    @Value("${pedidos.api.base-url}")
    private String pedidosBaseUrl;

    public PagoService(PagoRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    public PagoDto crearDesdeDto(PagoCreateDto dto) {
        validarPedidoExiste(dto.getPedidoId());

        Pago pago = new Pago();
        pago.setPedidoId(dto.getPedidoId());
        pago.setMetodoPago(dto.getMetodoPago());
        pago.setMonto(dto.getMonto());
        pago.setFechaPago(LocalDateTime.now());
        pago.setEstado("COMPLETADO");

        Pago guardado = repository.save(pago);

        return toDto(guardado);
    }

    public List<PagoDto> listar() {
        return repository.findAll().stream().map(this::toDto).toList();
    }

    public PagoDto obtener(Long id) {
        Pago pago = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pago no encontrado"));
        return toDto(pago);
    }

    private void validarPedidoExiste(Long pedidoId) {
        try {
            restTemplate.getForObject(pedidosBaseUrl + "/" + pedidoId, String.class);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new RuntimeException("Error: El pedido " + pedidoId + " no existe. No se puede pagar.");
        } catch (Exception ex) {
            throw new RuntimeException("Error: El servicio de Pedidos no está disponible.");
        }
    }

    private PagoDto toDto(Pago p) {
        PagoDto dto = new PagoDto();
        dto.setId(p.getId());
        dto.setPedidoId(p.getPedidoId());
        dto.setMetodoPago(p.getMetodoPago());
        dto.setMonto(p.getMonto());
        dto.setFechaPago(p.getFechaPago());
        dto.setEstado(p.getEstado());
        return dto;
    }
}
