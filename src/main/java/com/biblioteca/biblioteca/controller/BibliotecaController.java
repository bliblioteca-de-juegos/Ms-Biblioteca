package com.biblioteca.biblioteca.controller;

import com.biblioteca.biblioteca.dto.BibliotecaRequestDTO;
import com.biblioteca.biblioteca.dto.BibliotecaResponseDTO;
import com.biblioteca.biblioteca.service.BibliotecaService;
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
@RequiredArgsConstructor
public class BibliotecaController {

    private final BibliotecaService bibliotecaService;

    @GetMapping
    public List<BibliotecaResponseDTO> obtenerTodas() {
        return bibliotecaService.obtenerTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BibliotecaResponseDTO> obtenerPorId(@PathVariable Long id) {
        return bibliotecaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<BibliotecaResponseDTO> obtenerPorUsuario(@PathVariable Long usuarioId) {
        return bibliotecaService.obtenerPorUsuario(usuarioId);
    }

    @GetMapping("/usuario/{usuarioId}/juego/{juegoId}")
    public ResponseEntity<BibliotecaResponseDTO> obtenerPorUsuarioYJuego(
            @PathVariable Long usuarioId,
            @PathVariable Long juegoId) {
        return bibliotecaService.obtenerPorUsuarioYJuego(usuarioId, juegoId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<BibliotecaResponseDTO> agregar(@Valid @RequestBody BibliotecaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bibliotecaService.agregar(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        bibliotecaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/usuario/{usuarioId}")
    public ResponseEntity<Void> vaciarPorUsuario(@PathVariable Long usuarioId) {
        bibliotecaService.vaciarPorUsuario(usuarioId);
        return ResponseEntity.noContent().build();
    }
}
