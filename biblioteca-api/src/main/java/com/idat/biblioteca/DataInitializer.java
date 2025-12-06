package com.idat.biblioteca;

import com.idat.biblioteca.model.Rol;
import com.idat.biblioteca.repository.RolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RolRepository rolRepository;

    @Override
    public void run(String... args) throws Exception {
        // Crear roles si no existen
        if (rolRepository.findByNombre("ADMIN").isEmpty()) {
            Rol admin = new Rol();
            admin.setNombre("ADMIN");
            rolRepository.save(admin);
        }

        if (rolRepository.findByNombre("USER").isEmpty()) {
            Rol user = new Rol();
            user.setNombre("USER");
            rolRepository.save(user);
        }
    }
}