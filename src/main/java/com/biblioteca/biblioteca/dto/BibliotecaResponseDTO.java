package com.biblioteca.biblioteca.dto;

import java.time.LocalDateTime;

public record BibliotecaResponseDTO(
        Long id,
        Long usuarioId,
        Long juegoId,
        LocalDateTime agregadoEn,
        String origen,
        JuegoDTO juego
) {
}
