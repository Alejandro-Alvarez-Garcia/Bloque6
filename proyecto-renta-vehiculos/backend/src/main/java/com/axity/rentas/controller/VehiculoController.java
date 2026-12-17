package com.axity.rentas.controller;

import com.axity.rentas.dto.VehiculoRequest;
import com.axity.rentas.dto.VehiculoResponse;
import com.axity.rentas.service.VehiculoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/vehiculos")
public class VehiculoController {

    private final VehiculoService vehiculoService;

    public VehiculoController(VehiculoService vehiculoService) {
        this.vehiculoService = vehiculoService;
    }

    @GetMapping
    public ResponseEntity<List<VehiculoResponse>> listar() {
        return ResponseEntity.ok(vehiculoService.listar());
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<VehiculoResponse>> disponibles() {
        return ResponseEntity.ok(vehiculoService.listarDisponibles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehiculoResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(vehiculoService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<VehiculoResponse> crear(@Valid @RequestBody VehiculoRequest request) {
        return ResponseEntity.ok(vehiculoService.crear(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehiculoResponse> actualizar(@PathVariable Long id, @Valid @RequestBody VehiculoRequest request) {
        return ResponseEntity.ok(vehiculoService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        vehiculoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<VehiculoResponse> actualizarEstado(@PathVariable Long id,
                                                              @RequestBody Map<String, Object> body) {
        String estado = (String) body.get("estado");
        Boolean disponible = (Boolean) body.get("disponible");
        return ResponseEntity.ok(vehiculoService.actualizarEstado(id, estado, disponible));
    }
}
