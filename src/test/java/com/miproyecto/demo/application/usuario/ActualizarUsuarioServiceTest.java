package com.miproyecto.demo.application.usuario;

import com.miproyecto.demo.domain.exception.BadRequestException;
import com.miproyecto.demo.domain.model.Usuario;
import com.miproyecto.demo.domain.port.out.UsuarioRepositoryPort;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class ActualizarUsuarioServiceTest {

    @Test
    void deberiaActualizarUsuarioCuandoCorreoNoEstaDuplicado() {

        UsuarioRepositoryPort usuarioRepositoryPort = Mockito.mock(UsuarioRepositoryPort.class);

        Usuario usuarioActual = Usuario.builder()
                .id(1L)
                .nombre("Juan")
                .correo("juan@mail.com")
                .username("juan")
                .password("password_hash")
                .rol("ROLE_USER")
                .build();


        Usuario usuarioActualizado =Usuario.builder()
                .id(1L)
                .nombre("Juan Actualizado")
                .correo("juan.nuevo@mail.com")
                .username("juan")
                .password("password_hash")
                .rol("ROLE_USER")
                .build();

        Mockito.when(usuarioRepositoryPort.buscarPorId(1L))
                .thenReturn(Optional.of(usuarioActual));

        Mockito.when(usuarioRepositoryPort.buscarPorCorreo("juan.nuevo@mail.com"))
                .thenReturn(null);

        Mockito.when(usuarioRepositoryPort.guardar(Mockito.any(Usuario.class)))
                .thenReturn(usuarioActualizado);

        ActualizarUsuarioService service = new ActualizarUsuarioService(usuarioRepositoryPort);

        ActualizarUsuarioCommand command = new ActualizarUsuarioCommand(
                1L,
                "Juan Actualizado",
                "juan.nuevo@mail.com"
        );

        UsuarioResult resultado = service.actualizar(command);

        assertEquals(1L, resultado.getId());
        assertEquals("Juan Actualizado", resultado.getNombre());
        assertEquals("juan.nuevo@mail.com", resultado.getCorreo());

        Mockito.verify(usuarioRepositoryPort).buscarPorId(1L);
        Mockito.verify(usuarioRepositoryPort).buscarPorCorreo("juan.nuevo@mail.com");
        Mockito.verify(usuarioRepositoryPort).guardar(Mockito.any(Usuario.class));
    }

    @Test
    void deberiaLanzarErrorCuandoCorreoPerteneceAOtroUsuario() {

        UsuarioRepositoryPort usuarioRepositoryPort = Mockito.mock(UsuarioRepositoryPort.class);

        Usuario usuarioActual = Usuario.builder()
                .id(1L)
                .nombre("Juan")
                .correo("juan@mail.com")
                .username("juan")
                .password("password_hash")
                .rol("ROLE_USER")
                .build();

        Usuario otroUsuarioConEseCorreo = Usuario.builder()
                .id(2L)
                .nombre("Ana")
                .correo("correo.repetido@mail.com")
                .username("ana")
                .password("password_hash")
                .rol("ROLE_USER")
                .build();

        Mockito.when(usuarioRepositoryPort.buscarPorId(1L))
                .thenReturn(Optional.of(usuarioActual));

        Mockito.when(usuarioRepositoryPort.buscarPorCorreo("correo.repetido@mail.com"))
                .thenReturn(otroUsuarioConEseCorreo);

        ActualizarUsuarioService service = new ActualizarUsuarioService(usuarioRepositoryPort);

        ActualizarUsuarioCommand command = new ActualizarUsuarioCommand(
                1L,
                "Juan Actualizado",
                "correo.repetido@mail.com"
        );

        BadRequestException exception = assertThrows(
                BadRequestException.class,
                () -> service.actualizar(command)
        );

        assertEquals("El correo ya está registrado en otro usuario", exception.getMessage());

        Mockito.verify(usuarioRepositoryPort).buscarPorId(1L);
        Mockito.verify(usuarioRepositoryPort).buscarPorCorreo("correo.repetido@mail.com");
        Mockito.verify(usuarioRepositoryPort, Mockito.never()).guardar(Mockito.any(Usuario.class));
    }
}