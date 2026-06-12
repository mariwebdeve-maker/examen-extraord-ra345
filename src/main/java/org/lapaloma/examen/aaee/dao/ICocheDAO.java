package org.lapaloma.examen.aaee.dao;

import java.util.List;

import org.lapaloma.examen.aaee.vo.Coche;

public interface ICocheDAO {
    List<Coche> obtenerCochesPorMarca(String marca);

    Coche crearCoche(Coche coche);
}
