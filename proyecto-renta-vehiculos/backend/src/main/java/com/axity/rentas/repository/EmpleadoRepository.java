package com.axity.rentas.repository;

import com.axity.rentas.modelo.Empleado;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    Optional<Empleado> findByUsername(String username);
    boolean existsByUsername(String username);
    boolean existsByNumeroEmpleado(String numeroEmpleado);
}
