package org.lapaloma.examen.aaee.controller;

import java.net.URI;
import java.util.List;

import javax.validation.Valid;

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
@RequestMapping("/coches")
public class CocheController {

    private final CocheService cocheService;

    public CocheController(CocheService cocheService) {
        this.cocheService = cocheService;
    }

    @GetMapping
    public List<Coche> consultarCochesPorMarca(@RequestParam(required = false) String marca) {
        return cocheService.consultarCochesPorMarca(marca);
    }

    @PostMapping
    public ResponseEntity<Coche> crearNuevoCoche(@Valid @RequestBody Coche coche) {
        Coche creado = cocheService.crearNuevoCoche(coche);
        URI location = URI.create("/coches/" + creado.getId());
        return ResponseEntity.created(location).body(creado);
    }

}
