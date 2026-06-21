package com.biblioteca.biblioteca.service;

import com.biblioteca.biblioteca.client.JuegoClient;
import com.biblioteca.biblioteca.client.UsuarioClient;
import com.biblioteca.biblioteca.dto.BibliotecaResponseDTO;
import com.biblioteca.biblioteca.model.BibliotecaItem;
import com.biblioteca.biblioteca.repository.BibliotecaRepository;
import net.datafaker.Faker;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BibliotecaServiceTest {

    @Mock
    private BibliotecaRepository bibliotecaRepository;
    @Mock
    private JuegoClient juegoClient;
    @Mock
    private UsuarioClient usuarioClient;
    @InjectMocks
    private BibliotecaService bibliotecaService;

    private final Faker faker = new Faker();

    @Test
    void obtenerPorIdRetornaElJuegoDeLaBiblioteca() {
        Long id = faker.number().numberBetween(1L, 1000L);
        BibliotecaItem item = new BibliotecaItem(id, 10L, 20L, LocalDateTime.now(), "COMPRA");
        when(bibliotecaRepository.findById(id)).thenReturn(Optional.of(item));

        Optional<BibliotecaResponseDTO> resultado = bibliotecaService.obtenerPorId(id);

        assertTrue(resultado.isPresent());
        assertEquals("COMPRA", resultado.get().origen());
        assertEquals(20L, resultado.get().juegoId());
    }

    @Test
    void eliminarLanzaExcepcionCuandoElItemNoExiste() {
        Long id = faker.number().numberBetween(1L, 1000L);
        when(bibliotecaRepository.existsById(id)).thenReturn(false);

        assertThrows(IllegalArgumentException.class, () -> bibliotecaService.eliminar(id));
        verify(bibliotecaRepository, never()).deleteById(id);
    }
}
