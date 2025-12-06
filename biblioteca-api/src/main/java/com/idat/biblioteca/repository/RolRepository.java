package com.idat.biblioteca.repository;

import com.idat.biblioteca.model.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RolRepository extends JpaRepository<Rol, Long> {
    // Método extra para buscar por nombre ("ADMIN", "USUARIO")
    Optional<Rol> findByNombre(String nombre);
}