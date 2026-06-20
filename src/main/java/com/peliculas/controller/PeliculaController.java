package com.peliculas.controller;

import com.peliculas.model.Pelicula;
import com.peliculas.service.PeliculaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    private final PeliculaService service;

    public PeliculaController(PeliculaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Pelicula> listar() {
        return service.listar();
    }

    @PostMapping
    public Pelicula guardar(@RequestBody Pelicula pelicula) {
        return service.guardar(pelicula);
    }

    @GetMapping("/{id}")
    public Pelicula buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PutMapping("/{id}")
    public Pelicula actualizar(@PathVariable Long id,
                               @RequestBody Pelicula pelicula) {

        Pelicula existente = service.buscar(id);

        existente.setTitulo(pelicula.getTitulo());
        existente.setDirector(pelicula.getDirector());
        existente.setAnioLanzamiento(pelicula.getAnioLanzamiento());
        existente.setGenero(pelicula.getGenero());
        existente.setSinopsis(pelicula.getSinopsis());

        return service.guardar(existente);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}