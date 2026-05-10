package com.biblioteca.biblioteca.repository;

import com.biblioteca.biblioteca.model.BibliotecaItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BibliotecaRepository extends JpaRepository<BibliotecaItem, Long> {

    List<BibliotecaItem> findByUsuarioId(Long usuarioId);

    Optional<BibliotecaItem> findByUsuarioIdAndJuegoId(Long usuarioId, Long juegoId);

    boolean existsByUsuarioIdAndJuegoId(Long usuarioId, Long juegoId);

    void deleteByUsuarioId(Long usuarioId);
}
