package com.idat.biblioteca.repository;

import com.idat.biblioteca.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    // Spring Data crea el SQL solo con ver este nombre
    boolean existsByIsbn(String isbn);
}