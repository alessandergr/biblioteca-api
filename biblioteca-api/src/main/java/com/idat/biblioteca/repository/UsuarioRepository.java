package com.idat.biblioteca.repository;

import com.idat.biblioteca.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Buscar usuario para el Login
    Optional<Usuario> findByUsername(String username);

    // Verificar si ya existe el usuario o email (para validaciones)
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}