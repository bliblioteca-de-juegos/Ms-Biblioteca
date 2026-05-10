package com.biblioteca.biblioteca.dto;

public record UsuarioDTO(
        Long id,
        String nombre,
        String apellido,
        String email,
        String nombreUsuario
) {
}
