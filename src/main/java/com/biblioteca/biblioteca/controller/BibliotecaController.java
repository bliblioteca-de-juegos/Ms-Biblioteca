package com.biblioteca.biblioteca.controller;

import com.biblioteca.biblioteca.dto.BibliotecaRequestDTO;
import com.biblioteca.biblioteca.dto.BibliotecaResponseDTO;
import com.biblioteca.biblioteca.service.BibliotecaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v2/biblioteca")
@Tag(name = "Biblioteca", description = "Operaciones de la biblioteca de juegos del usuario")
@RequiredArgsConstructor
public class BibliotecaController {

    private final BibliotecaService bibliotecaService;

    @GetMapping
    @Operation(summary = "Listar todos los elementos de biblioteca")
    public List<BibliotecaResponseDTO> obtenerTodas() {
        return bibliotecaService.obtenerTodas();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un elemento de biblioteca por ID")
    public ResponseEntity<BibliotecaResponseDTO> obtenerPorId(@PathVariable Long id) {
        return bibliotecaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/usuario/{usuarioId}")
    @Operation(summary = "Listar la biblioteca de un usuario")
    public List<BibliotecaResponseDTO> obtenerPorUsuario(@PathVariable Long usuarioId) {
        return bibliotecaService.obtenerPorUsuario(usuarioId);
    }

    @GetMapping("/usuario/{usuarioId}/juego/{juegoId}")
    @Operation(summary = "Obtener un juego de la biblioteca de un usuario")
    public ResponseEntity<BibliotecaResponseDTO> obtenerPorUsuarioYJuego(
            @PathVariable Long usuarioId,
            @PathVariable Long juegoId) {
        return bibliotecaService.obtenerPorUsuarioYJuego(usuarioId, juegoId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Agregar un juego a la biblioteca")
    public ResponseEntity<BibliotecaResponseDTO> agregar(@Valid @RequestBody BibliotecaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bibliotecaService.agregar(dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un elemento de biblioteca")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        bibliotecaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/usuario/{usuarioId}")
    @Operation(summary = "Vaciar la biblioteca de un usuario")
    public ResponseEntity<Void> vaciarPorUsuario(@PathVariable Long usuarioId) {
        bibliotecaService.vaciarPorUsuario(usuarioId);
        return ResponseEntity.noContent().build();
    }
}
