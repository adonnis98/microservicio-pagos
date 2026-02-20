package com.restaurante.pagos.microservicio_pagos.pagos.repository;

import com.restaurante.pagos.microservicio_pagos.pagos.entity.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Long> {
}
