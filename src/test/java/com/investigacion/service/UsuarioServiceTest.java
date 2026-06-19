package com.investigacion.service;

import com.investigacion.exception.UsuarioNotFoundException;
import com.investigacion.model.Usuario;
import com.investigacion.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    @Test
    void listarTodos_deberiaRetornarListaDeUsuarios() {
        List<Usuario> mockUsuarios = Arrays.asList(
                new Usuario("Ana", "ana@mail.com"),
                new Usuario("Luis", "luis@mail.com")
        );
        when(usuarioRepository.findAll()).thenReturn(mockUsuarios);

        List<Usuario> resultado = usuarioService.listarTodos();

        assertEquals(2, resultado.size());
        verify(usuarioRepository).findAll();
    }

    @Test
    void obtenerPorId_cuandoExiste_deberiaRetornarUsuario() {
        Usuario mockUsuario = new Usuario("Ana", "ana@mail.com");
        mockUsuario.setId(1L);
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(mockUsuario));

        Usuario resultado = usuarioService.obtenerPorId(1L);

        assertNotNull(resultado);
        assertEquals("Ana", resultado.getNombre());
        assertEquals("ana@mail.com", resultado.getEmail());
        verify(usuarioRepository).findById(1L);
    }

    @Test
    void obtenerPorId_cuandoNoExiste_deberiaLanzarExcepcion() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(UsuarioNotFoundException.class,
                () -> usuarioService.obtenerPorId(99L));

        verify(usuarioRepository).findById(99L);
    }

    @Test
    void guardar_deberiaRetornarUsuarioGuardado() {
        Usuario usuario = new Usuario("Ana", "ana@mail.com");
        when(usuarioRepository.save(usuario)).thenReturn(usuario);

        Usuario resultado = usuarioService.guardar(usuario);

        assertNotNull(resultado);
        assertEquals("Ana", resultado.getNombre());
        verify(usuarioRepository).save(usuario);
    }

    @Test
    void eliminar_deberiaLlamarAlRepositorio() {
        doNothing().when(usuarioRepository).deleteById(1L);

        usuarioService.eliminar(1L);

        verify(usuarioRepository).deleteById(1L);
    }

    @Test
    void obtenerPorId_cuandoExiste_verifyLlamadaAlRepositorio() {
        Usuario mockUsuario = new Usuario("Ana", "ana@mail.com");
        mockUsuario.setId(1L);
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(mockUsuario));

        usuarioService.obtenerPorId(1L);

        verify(usuarioRepository, times(1)).findById(1L);
    }

    @Test
    void obtenerPorId_cuandoNoExiste_verifyLlamadaAlRepositorio() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(UsuarioNotFoundException.class,
                () -> usuarioService.obtenerPorId(99L));

        verify(usuarioRepository, times(1)).findById(99L);
    }
}
