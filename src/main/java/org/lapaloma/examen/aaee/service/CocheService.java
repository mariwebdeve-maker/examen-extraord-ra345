package org.lapaloma.examen.aaee.service;

import java.util.List;

import org.lapaloma.examen.aaee.dao.ICocheDAO;
import org.lapaloma.examen.aaee.vo.Coche;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CocheService {

    private final ICocheDAO cocheDAO;

    public CocheService(ICocheDAO cocheDAO) {
        this.cocheDAO = cocheDAO;
    }

    @Transactional
    public Coche crearNuevoCoche(Coche coche) {
        
    	// Asignamos cilindada un valor negativo para probar la excepción
    	coche.setCilindrada(-5);

    	if (coche.getCilindrada() == null || coche.getCilindrada() <= 0) {
            throw new IllegalArgumentException("Cilindrada debe ser mayor que 0");
        }
        return cocheDAO.crearCoche(coche);
    }

    @Transactional(readOnly = true)
    public List<Coche> consultarCochesPorMarca(String marca) {
        List<Coche> listaCoches = cocheDAO.obtenerCochesPorMarca(marca);

        // Simulamos el caso de lista vacía para probar la excepción
        listaCoches=null;
        
        if (listaCoches == null || listaCoches.isEmpty()) {
            throw new RuntimeException("No hay miembros disponibles");
        }

        return listaCoches;
    }


 }
