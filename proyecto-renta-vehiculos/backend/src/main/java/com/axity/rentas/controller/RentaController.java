package com.axity.rentas.controller;

import com.axity.rentas.dto.RentaRequest;
import com.axity.rentas.dto.RentaResponse;
import com.axity.rentas.service.RentaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rentas")
public class RentaController {

    private final RentaService rentaService;

    public RentaController(RentaService rentaService) {
        this.rentaService = rentaService;
    }

    @GetMapping
    public ResponseEntity<List<RentaResponse>> listar() {
        return ResponseEntity.ok(rentaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RentaResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(rentaService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<RentaResponse> crear(@Valid @RequestBody RentaRequest request,
                                                @AuthenticationPrincipal UserDetails userDetails) {
        Long empleadoId = Long.parseLong(userDetails.getUsername());
        return ResponseEntity.ok(rentaService.crear(request, empleadoId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        rentaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
