package com.miproyecto.demo.infrastructure.adapter.in.web;

import com.miproyecto.demo.domain.port.in.usuario.ListarUsuariosUseCase;
import com.miproyecto.demo.infrastructure.adapter.in.web.response.MensajeResponse;
import com.miproyecto.demo.infrastructure.adapter.in.web.request.UsuarioRequest;
import com.miproyecto.demo.infrastructure.adapter.in.web.response.UsuarioResponse;
import com.miproyecto.demo.domain.port.in.usuario.EliminarUsuarioUseCase;
import com.miproyecto.demo.domain.port.in.usuario.ObtenerUsuarioUseCase;
import com.miproyecto.demo.application.usuario.CrearUsuarioCommand;
import com.miproyecto.demo.domain.port.in.usuario.CrearUsuarioUseCase;

import com.miproyecto.demo.application.usuario.ActualizarUsuarioCommand;
import com.miproyecto.demo.domain.port.in.usuario.ActualizarUsuarioUseCase;

import com.miproyecto.demo.infrastructure.mapper.UsuarioMapper;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import com.miproyecto.demo.application.usuario.UsuarioResult;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {


    private final ListarUsuariosUseCase listarUsuariosUseCase;
    private final ObtenerUsuarioUseCase obtenerUsuarioUseCase;
    private final EliminarUsuarioUseCase eliminarUsuarioUseCase;
    private final ActualizarUsuarioUseCase actualizarUsuarioUseCase;
    private final CrearUsuarioUseCase crearUsuarioUseCase;
    private final UsuarioMapper usuarioMapper;

    public UsuarioController(
            ListarUsuariosUseCase listarUsuariosUseCase,
            ObtenerUsuarioUseCase obtenerUsuarioUseCase,
            EliminarUsuarioUseCase eliminarUsuarioUseCase,
            ActualizarUsuarioUseCase actualizarUsuarioUseCase,
            CrearUsuarioUseCase crearUsuarioUseCase,
            UsuarioMapper usuarioMapper
    ) {

        this.listarUsuariosUseCase = listarUsuariosUseCase;
        this.obtenerUsuarioUseCase = obtenerUsuarioUseCase;
        this.eliminarUsuarioUseCase = eliminarUsuarioUseCase;
        this.actualizarUsuarioUseCase = actualizarUsuarioUseCase;
        this.crearUsuarioUseCase = crearUsuarioUseCase;
        this.usuarioMapper = usuarioMapper;
    }
    @PostMapping
    public UsuarioResponse crear(@Valid @RequestBody UsuarioRequest request) {

        CrearUsuarioCommand command = new CrearUsuarioCommand(
                request.getNombre(),
                request.getCorreo()
        );

        UsuarioResult result = crearUsuarioUseCase.crear(command);

        return usuarioMapper.toResponse(result);
    }

    @GetMapping
    public List<UsuarioResponse> list() {
        return listarUsuariosUseCase.listar()
                .stream()
                .map(usuarioMapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public UsuarioResponse getById(@PathVariable Long id){
        UsuarioResult result = obtenerUsuarioUseCase.obtenerPorId(id);
        return usuarioMapper.toResponse(result);
    }

    @PutMapping("/{id}")
    public UsuarioResponse actualizar(@PathVariable Long id, @Valid @RequestBody UsuarioRequest request) {

        ActualizarUsuarioCommand command = new ActualizarUsuarioCommand(
                id,
                request.getNombre(),
                request.getCorreo()
        );

        UsuarioResult result = actualizarUsuarioUseCase.actualizar(command);

        return usuarioMapper.toResponse(result);
    }

    @DeleteMapping("/{id}")
    public MensajeResponse delete(@PathVariable Long id) {
        eliminarUsuarioUseCase.eliminar(id);
        return new MensajeResponse("Usuario eliminado correctamente");
    }



}
