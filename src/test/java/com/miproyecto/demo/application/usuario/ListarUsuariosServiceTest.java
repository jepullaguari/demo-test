package com.miproyecto.demo.application.usuario;

import com.miproyecto.demo.domain.model.Usuario;
import com.miproyecto.demo.domain.port.out.UsuarioRepositoryPort;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ListarUsuariosServiceTest {

    @Test
    void deberiaListarUsuarios() {

        // 1. Crear mock del puerto
        UsuarioRepositoryPort usuarioRepositoryPort = Mockito.mock(UsuarioRepositoryPort.class);

        // 2. Definir comportamiento del mock
        List<Usuario> usuariosMock = List.of(
                Usuario.builder()
                        .id(1L)
                        .nombre("Juan")
                        .correo("juan@mail.com")
                        .username("juan")
                        .password("pass")
                        .rol("ROLE_USER")
                        .build(),
                Usuario.builder()
                        .id(2L)
                        .nombre("Ana")
                        .correo("ana@mail.com")
                        .username("ana")
                        .password("pass")
                        .rol("ROLE_USER")
                        .build());

        Mockito.when(usuarioRepositoryPort.listar())
                .thenReturn(usuariosMock);

        // 3. Crear servicio con el mock
        ListarUsuariosService service = new ListarUsuariosService(usuarioRepositoryPort);

        // 4. Ejecutar caso de uso
        List<UsuarioResult> resultado = service.listar();

        // 5. Verificar resultados
        assertEquals(2, resultado.size());
        assertEquals("Juan", resultado.get(0).getNombre());
        assertEquals("Ana", resultado.get(1).getNombre());
    }
}