package com.idat.biblioteca.controller;

import com.idat.biblioteca.model.Libro;
import com.idat.biblioteca.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    @Autowired
    private LibroRepository libroRepository;

    // 1. LISTAR TODOS LOS LIBROS (Cualquiera con login puede ver esto)
    @GetMapping
    public List<Libro> listarLibros() {
        return libroRepository.findAll();
    }

    // 2. CREAR UN LIBRO (Solo ADMIN debería poder, lo validaremos en la seguridad)
    @PostMapping
    public ResponseEntity<Libro> crearLibro(@RequestBody Libro libro) {
        Libro nuevoLibro = libroRepository.save(libro);
        return ResponseEntity.ok(nuevoLibro);
    }
}