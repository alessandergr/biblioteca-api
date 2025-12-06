package com.idat.biblioteca.controller;

import com.idat.biblioteca.dto.PrestamoRequest;
import com.idat.biblioteca.model.Libro;
import com.idat.biblioteca.model.Prestamo;
import com.idat.biblioteca.model.Usuario;
import com.idat.biblioteca.repository.LibroRepository;
import com.idat.biblioteca.repository.PrestamoRepository;
import com.idat.biblioteca.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    @Autowired
    private PrestamoRepository prestamoRepository;

    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    // 1. REGISTRAR PRÉSTAMO (Solo ADMIN)
    @PostMapping("/registrar")
    public ResponseEntity<?> registrarPrestamo(@RequestBody PrestamoRequest request) {

        // A. Validar que el libro exista
        Libro libro = libroRepository.findById(request.getLibroId())
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        // B. Validar que el libro esté disponible
        if (!libro.isDisponible()) {
            return ResponseEntity.badRequest().body("El libro ya está prestado.");
        }

        // C. Validar que el usuario exista
        Usuario usuario = usuarioRepository.findById(request.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // D. Crear el Préstamo
        Prestamo prestamo = new Prestamo();
        prestamo.setLibro(libro);
        prestamo.setUsuario(usuario);
        prestamo.setFechaPrestamo(LocalDate.now());
        prestamo.setFechaDevolucion(request.getFechaDevolucion());

        // E. Marcar libro como NO DISPONIBLE y guardar todo
        libro.setDisponible(false);
        libroRepository.save(libro); // Actualizamos el libro
        prestamoRepository.save(prestamo); // Guardamos el préstamo

        return ResponseEntity.ok("Préstamo registrado con éxito");
    }

    // 2. VER MIS PRÉSTAMOS (Usuario Normal)
    @GetMapping("/mis-prestamos")
    public List<Prestamo> misPrestamos() {
        // Obtenemos el usuario que está logueado actualmente
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Buscamos solo los préstamos de ESE usuario
        return prestamoRepository.findByUsuarioId(usuario.getId());
    }
}