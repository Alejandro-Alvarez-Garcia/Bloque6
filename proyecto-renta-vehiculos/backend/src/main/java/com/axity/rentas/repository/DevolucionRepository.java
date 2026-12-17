package com.axity.rentas.repository;

import com.axity.rentas.modelo.Devolucion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DevolucionRepository extends JpaRepository<Devolucion, Long> {
    Devolucion findByRentaId(Long rentaId);
}
