package org.lapaloma.examen.aaee.service;

import java.util.List;

import org.lapaloma.examen.aaee.dao.ICocheDAO;
import org.lapaloma.examen.aaee.excepcion.CocheNoEncontradoException;
import org.lapaloma.examen.aaee.vo.Coche;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CocheService {

    private final ICocheDAO cocheDAO;

    public CocheService(ICocheDAO cocheDAO) {
        this.cocheDAO = cocheDAO;
    }

    @Transactional(readOnly = true)
    public List<Coche> consultarCochesPorMarca(String marca) {
        return cocheDAO.obtenerCochesPorMarca(marca);
    }

    @Transactional
    public Coche crearNuevoCoche(Coche coche) {
        if (coche.getCilindrada() == null || coche.getCilindrada() <= 0) {
            throw new IllegalArgumentException("Cilindrada debe ser mayor que 0");
        }
        return cocheDAO.crearCoche(coche);
    }

    @Transactional(readOnly = true)
    public Coche obtenerPorId(Integer id) {
        return cocheRepository.findById(id).orElseThrow(() -> new CocheNoEncontradoException("Coche con id '" + id + "' no encontrado"));
    }
}
