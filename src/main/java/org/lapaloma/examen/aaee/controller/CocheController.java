package org.lapaloma.examen.aaee.controller;

import java.net.URI;
import java.util.List;

import org.lapaloma.examen.aaee.service.CocheService;
import org.lapaloma.examen.aaee.vo.Coche;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/concesionario/coches")
public class CocheController {

    private final CocheService cocheService;

    public CocheController(CocheService cocheService) {
        this.cocheService = cocheService;
    }

    /**
     * GET /concesionario/coches - Obtiene la lista de todos los coches
     * GET /concesionario/coches?marca=Renault - Obtiene la lista de coches filtrada por marca (opcional)
     * 
     * @return List<Miembro> lista de todos los miembros en formato JSON
     */
    @GetMapping
    public List<Coche> consultarCochesPorMarca(@RequestParam(required = false) String marca) {
        return cocheService.consultarCochesPorMarca(marca);
    }

    @PostMapping
    public ResponseEntity<Coche> crearNuevoCoche(@RequestBody Coche coche) {
        Coche creado = cocheService.crearNuevoCoche(coche);
        URI location = URI.create("/coches/" + creado.getId());
        return ResponseEntity.created(location).body(creado);
    }

}
