package com.idat.biblioteca.controller;

import com.idat.biblioteca.dto.AuthResponse;
import com.idat.biblioteca.dto.LoginRequest;
import com.idat.biblioteca.dto.RegisterRequest;
import com.idat.biblioteca.model.Rol;
import com.idat.biblioteca.model.Usuario;
import com.idat.biblioteca.repository.RolRepository;
import com.idat.biblioteca.repository.UsuarioRepository;
import com.idat.biblioteca.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.Set;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsService userDetailsService;

    // ENDPOINT DE REGISTRO
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest registerRequest) {
        // 1. Validar si ya existe
        if (usuarioRepository.existsByUsername(registerRequest.getUsername())) {
            return ResponseEntity.badRequest().body("Error: El username ya está en uso");
        }

        // 2. Crear el usuario nuevo
        Usuario usuario = new Usuario();
        usuario.setUsername(registerRequest.getUsername());
        usuario.setEmail(registerRequest.getEmail());
        usuario.setPassword(passwordEncoder.encode(registerRequest.getPassword())); // ENCRIPTAR PASSWORD

        // 3. Asignar Roles
        Set<Rol> roles = new HashSet<>();
        if (registerRequest.getRoles() != null) {
            for (String rolNombre : registerRequest.getRoles()) {
                Rol rol = rolRepository.findByNombre(rolNombre)
                        .orElseThrow(() -> new RuntimeException("Error: Rol no encontrado. (Debes crear los roles en BD primero)"));
                roles.add(rol);
            }
        }
        usuario.setRoles(roles);

        // 4. Guardar en BD
        usuarioRepository.save(usuario);

        return ResponseEntity.ok("Usuario registrado exitosamente");
    }

    // ENDPOINT DE LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> createToken(@RequestBody LoginRequest loginRequest) {
        try {
            // 1. Autenticar (verifica usuario y contraseña)
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
            );
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Usuario o contraseña incorrectos");
        }

        // 2. Si pasó, generamos el token
        final UserDetails userDetails = userDetailsService.loadUserByUsername(loginRequest.getUsername());
        final String jwt = jwtUtil.generateToken(userDetails.getUsername());

        return ResponseEntity.ok(new AuthResponse(jwt));
    }
}