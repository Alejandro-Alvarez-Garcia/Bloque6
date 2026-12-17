package com.axity.rentas.controller;

import com.axity.rentas.dto.DevolucionRequest;
import com.axity.rentas.dto.DevolucionResponse;
import com.axity.rentas.service.DevolucionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/devoluciones")
public class DevolucionController {

    private final DevolucionService devolucionService;

    public DevolucionController(DevolucionService devolucionService) {
        this.devolucionService = devolucionService;
    }

    @GetMapping
    public ResponseEntity<List<DevolucionResponse>> listar() {
        return ResponseEntity.ok(devolucionService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DevolucionResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(devolucionService.obtenerPorId(id));
    }

    @PostMapping("/rentas/{rentaId}")
    public ResponseEntity<DevolucionResponse> registrar(@PathVariable Long rentaId,
                                                         @RequestBody DevolucionRequest request) {
        return ResponseEntity.ok(devolucionService.registrar(rentaId, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        devolucionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
