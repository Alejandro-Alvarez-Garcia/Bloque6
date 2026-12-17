package com.axity.rentas.service;

import com.axity.rentas.dto.CategoriaRequest;
import com.axity.rentas.modelo.Categoria;
import com.axity.rentas.repository.CategoriaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoriaServiceTest {

    @Mock
    private CategoriaRepository categoriaRepository;

    @InjectMocks
    private CategoriaService categoriaService;

    @Test
    void crearCategoriaExitoso() {
        CategoriaRequest request = new CategoriaRequest();
        request.setNombre("Económico");
        request.setDescripcion("Barato");
        request.setTarifaBase(25.0);

        when(categoriaRepository.existsByNombre("Económico")).thenReturn(false);
        Categoria categoriaGuardada = new Categoria("Económico", "Barato", 25.0);
        categoriaGuardada.setId(1L);
        when(categoriaRepository.save(any(Categoria.class))).thenReturn(categoriaGuardada);

        var resultado = categoriaService.crear(request);

        assertNotNull(resultado);
        assertEquals("Económico", resultado.getNombre());
        verify(categoriaRepository).save(any(Categoria.class));
    }

    @Test
    void crearCategoriaDuplicadoLanzaExcepcion() {
        CategoriaRequest request = new CategoriaRequest();
        request.setNombre("Económico");
        when(categoriaRepository.existsByNombre("Económico")).thenReturn(true);

        assertThrows(RuntimeException.class, () -> categoriaService.crear(request));
        verify(categoriaRepository, never()).save(any(Categoria.class));
    }
}
