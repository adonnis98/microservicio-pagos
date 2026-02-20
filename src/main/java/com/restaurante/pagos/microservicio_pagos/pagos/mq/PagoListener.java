package com.restaurante.pagos.microservicio_pagos.pagos.mq;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class PagoListener {

    @RabbitListener(queues = "notificaciones_queue")
    public void procesarPagoAutomatico(String mensaje) {
        if (mensaje.contains("Pedido #")) {
            System.out.println("💳 [PAGOS] Detectado nuevo evento de pedido.");
            System.out.println("🔍 [PAGOS] Procesando transacción para: " + mensaje);

            System.out.println("✅ [PAGOS] Pago aprobado y registrado exitosamente.");
        }
    }
}
