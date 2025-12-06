package com.idat.biblioteca.repository;

import com.idat.biblioteca.model.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {
    // Buscar todos los préstamos de un usuario específico
    List<Prestamo> findByUsuarioId(Long usuarioId);
}