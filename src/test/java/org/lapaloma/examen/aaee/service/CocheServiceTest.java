package org.lapaloma.examen.aaee.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.lapaloma.examen.aaee.dao.ICocheDAO;
import org.lapaloma.examen.aaee.vo.Coche;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class CocheServiceTest {

    @Mock
    private ICocheDAO cocheDAO;

    @InjectMocks
    private CocheService cocheService;

    @Test
    void consultarCochesPorMarca_marcaExistente_devuelveLista() {
        List<Coche> lista = Arrays.asList(
                new Coche(1, "Seat", "Ibiza", 1200),
                new Coche(2, "Seat", "Leon", 1400),
                new Coche(3, "Seat", "Toledo", 1600));

        when(cocheDAO.obtenerCochesPorMarca("Seat")).thenReturn(lista);

        List<Coche> resultado = cocheService.consultarCochesPorMarca("Seat");

        assertEquals(3, resultado.size());
        verify(cocheDAO).obtenerCochesPorMarca("Seat");
    }

    @Test
    void consultarCochesPorMarca_marcaInexistente_devuelveListaVacia() {
        when(cocheDAO.obtenerCochesPorMarca("Ferrari")).thenReturn(Collections.emptyList());

        List<Coche> resultado = cocheService.consultarCochesPorMarca("Ferrari");

        assertTrue(resultado.isEmpty());
        verify(cocheDAO).obtenerCochesPorMarca("Ferrari");
    }

    @Test
    void crearNuevoCoche_cilindradaNula_lanzaIllegalArgumentException() {
        Coche coche = new Coche(null, "Volkswagen", "Golf", null);

        assertThrows(IllegalArgumentException.class, () -> cocheService.crearNuevoCoche(coche));
    }

    @Test
    void crearNuevoCoche_cilindradaNoPositiva_lanzaIllegalArgumentException() {
        Coche coche = new Coche(null, "Renault", "Clio", 0);

        assertThrows(IllegalArgumentException.class, () -> cocheService.crearNuevoCoche(coche));
    }

    @Test
    void crearNuevoCoche_datosValidos_devuelveCocheCreado() {
        Coche entrada = new Coche(null, "Volkswagen", "Golf", 2000);
        Coche creado = new Coche(10, "Volkswagen", "Golf", 2000);

        when(cocheDAO.crearCoche(entrada)).thenReturn(creado);

        Coche resultado = cocheService.crearNuevoCoche(entrada);

        assertNotNull(resultado);
        assertEquals(creado.getId(), resultado.getId());
        verify(cocheDAO).crearCoche(entrada);
    }

}
