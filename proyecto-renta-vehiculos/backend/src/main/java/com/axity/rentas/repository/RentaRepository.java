package com.axity.rentas.repository;

import com.axity.rentas.modelo.Renta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RentaRepository extends JpaRepository<Renta, Long> {
    long countByEstado(String estado);
}
