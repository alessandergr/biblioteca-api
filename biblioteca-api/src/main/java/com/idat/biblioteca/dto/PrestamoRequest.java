package com.idat.biblioteca.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class PrestamoRequest {
    private Long usuarioId; // ¿A quién se lo presto?
    private Long libroId;   // ¿Qué libro se lleva?
    private LocalDate fechaDevolucion; // ¿Cuándo lo devuelve?
}