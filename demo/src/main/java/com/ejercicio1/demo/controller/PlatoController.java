package com.ejercicio1.demo.controller;

import com.ejercicio1.demo.model.Plato;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/platos")
public class PlatoController {

    private List<Plato> listaPlatos = new ArrayList<>();

    @GetMapping
    public List<Plato> obtenerPlatos() {
        return listaPlatos;
    }

    @GetMapping("/{numero}")
    public Plato buscarPlato(@PathVariable int numero) {
        for (Plato p : listaPlatos) {
            if (p.getNumero() == numero) {
                return p;
            }
        }
        throw new RuntimeException("Plato no encontrado");
    }

    @PostMapping
    public Plato guardarPlato(@RequestBody Plato plato) {

        if (plato.getPrecio() <= 0) {
            throw new RuntimeException("El precio debe ser mayor a 0");
        }

        for (Plato p : listaPlatos) {
            if (p.getNumero() == plato.getNumero()) {
                throw new RuntimeException("Ya existe un plato con ese número");
            }
        }

        listaPlatos.add(plato);
        return plato;
    }
}