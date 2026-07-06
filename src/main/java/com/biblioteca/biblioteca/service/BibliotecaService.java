package com.biblioteca.biblioteca.service;

import org.springframework.beans.factory.annotation.Autowired;
import com.biblioteca.biblioteca.client.JuegoClient;
import com.biblioteca.biblioteca.client.UsuarioClient;
import com.biblioteca.biblioteca.dto.BibliotecaRequestDTO;
import com.biblioteca.biblioteca.dto.BibliotecaResponseDTO;
import com.biblioteca.biblioteca.dto.JuegoDTO;
import com.biblioteca.biblioteca.model.BibliotecaItem;
import com.biblioteca.biblioteca.repository.BibliotecaRepository;
import feign.FeignException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
@Service
public class BibliotecaService {
    @Autowired
    private BibliotecaRepository bibliotecaRepository;
    @Autowired
    private JuegoClient juegoClient;
    @Autowired
    private UsuarioClient usuarioClient;
    public List<BibliotecaResponseDTO> obtenerTodas() {
        return bibliotecaRepository.findAll().stream()
                .map(this::mapToDTO)
                .toList();
    }
    public Optional<BibliotecaResponseDTO> obtenerPorId(Long id) {
        return bibliotecaRepository.findById(id).map(this::mapToDTO);
    }
    public List<BibliotecaResponseDTO> obtenerPorUsuario(Long usuarioId) {
        validarUsuario(usuarioId);
        return bibliotecaRepository.findByUsuarioId(usuarioId).stream()
                .map(this::mapToDTO)
                .toList();
    }
    public Optional<BibliotecaResponseDTO> obtenerPorUsuarioYJuego(Long usuarioId, Long juegoId) {
        validarUsuario(usuarioId);
        validarJuego(juegoId);
        return bibliotecaRepository.findByUsuarioIdAndJuegoId(usuarioId, juegoId)
                .map(this::mapToDTO);
    }
    @Transactional
    public BibliotecaResponseDTO agregar(BibliotecaRequestDTO dto) {
        validarUsuario(dto.getUsuarioId());
        validarJuego(dto.getJuegoId());
        if (bibliotecaRepository.existsByUsuarioIdAndJuegoId(dto.getUsuarioId(), dto.getJuegoId())) {
            throw new IllegalArgumentException("El juego ya existe en la biblioteca del usuario");
        }
        String origen = dto.getOrigen() == null || dto.getOrigen().isBlank() ? "COMPRA" : dto.getOrigen();
        BibliotecaItem item = new BibliotecaItem(
                null,
                dto.getUsuarioId(),
                dto.getJuegoId(),
                LocalDateTime.now(),
                origen
        );
        return mapToDTO(bibliotecaRepository.save(item));
    }
    @Transactional
    public void eliminar(Long id) {
        if (!bibliotecaRepository.existsById(id)) {
            throw new IllegalArgumentException("No existe un item de biblioteca con id " + id);
        }
        bibliotecaRepository.deleteById(id);
    }
    @Transactional
    public void vaciarPorUsuario(Long usuarioId) {
        validarUsuario(usuarioId);
        bibliotecaRepository.deleteByUsuarioId(usuarioId);
    }
    private BibliotecaResponseDTO mapToDTO(BibliotecaItem item) {
        return new BibliotecaResponseDTO(
                item.getId(),
                item.getUsuarioId(),
                item.getJuegoId(),
                item.getAgregadoEn(),
                item.getOrigen(),
                obtenerJuegoSeguro(item.getJuegoId())
        );
    }
    private void validarUsuario(Long usuarioId) {
        try {
            usuarioClient.obtenerUsuario(usuarioId);
        } catch (WebClientResponseException.NotFound e) {
            throw new IllegalArgumentException("No existe un usuario con id " + usuarioId);
        }
    }
    private void validarJuego(Long juegoId) {
        try {
            juegoClient.obtenerJuego(juegoId);
        } catch (FeignException.NotFound e) {
            throw new IllegalArgumentException("No existe un juego con id " + juegoId);
        }
    }
    private JuegoDTO obtenerJuegoSeguro(Long juegoId) {
        try {
            return juegoClient.obtenerJuego(juegoId);
        } catch (FeignException e) {
            return null;
        }
    }
}
