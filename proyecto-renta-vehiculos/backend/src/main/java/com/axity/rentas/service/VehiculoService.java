package com.axity.rentas.service;

import com.axity.rentas.dto.VehiculoRequest;
import com.axity.rentas.dto.VehiculoResponse;
import com.axity.rentas.modelo.Categoria;
import com.axity.rentas.modelo.Vehiculo;
import com.axity.rentas.repository.CategoriaRepository;
import com.axity.rentas.repository.VehiculoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class VehiculoService {

    private final VehiculoRepository vehiculoRepository;
    private final CategoriaRepository categoriaRepository;

    public VehiculoService(VehiculoRepository vehiculoRepository, CategoriaRepository categoriaRepository) {
        this.vehiculoRepository = vehiculoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<VehiculoResponse> listar() {
        return vehiculoRepository.findAll().stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    public List<VehiculoResponse> listarDisponibles() {
        return vehiculoRepository.findAll().stream()
                .filter(Vehiculo::getDisponible)
                .map(this::toResponse).collect(Collectors.toList());
    }

    public VehiculoResponse obtenerPorId(Long id) {
        Vehiculo v = vehiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));
        return toResponse(v);
    }

    @Transactional
    public VehiculoResponse crear(VehiculoRequest request) {
        if (vehiculoRepository.existsByPlaca(request.getPlaca())) {
            throw new RuntimeException("La placa ya existe");
        }
        Categoria categoria = categoriaRepository.findById(request.getCategoriaId())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        Vehiculo vehiculo = new Vehiculo(request.getPlaca(), request.getMarca(), request.getModelo(),
                request.getAnio(), categoria, "DISPONIBLE", true);
        return toResponse(vehiculoRepository.save(vehiculo));
    }

    @Transactional
    public VehiculoResponse actualizar(Long id, VehiculoRequest request) {
        Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));
        vehiculo.setPlaca(request.getPlaca());
        vehiculo.setMarca(request.getMarca());
        vehiculo.setModelo(request.getModelo());
        vehiculo.setAnio(request.getAnio());
        Categoria categoria = categoriaRepository.findById(request.getCategoriaId())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        vehiculo.setCategoria(categoria);
        return toResponse(vehiculoRepository.save(vehiculo));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!vehiculoRepository.existsById(id)) {
            throw new RuntimeException("Vehículo no encontrado");
        }
        vehiculoRepository.deleteById(id);
    }

    @Transactional
    public VehiculoResponse actualizarEstado(Long id, String estado, Boolean disponible) {
        Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));
        vehiculo.setEstado(estado);
        vehiculo.setDisponible(disponible);
        return toResponse(vehiculoRepository.save(vehiculo));
    }

    private VehiculoResponse toResponse(Vehiculo v) {
        return new VehiculoResponse(v.getId(), v.getPlaca(), v.getMarca(), v.getModelo(), v.getAnio(),
                v.getCategoria() != null ? v.getCategoria().getId() : null,
                v.getCategoria() != null ? v.getCategoria().getNombre() : null,
                v.getEstado(), v.getDisponible());
    }
}
