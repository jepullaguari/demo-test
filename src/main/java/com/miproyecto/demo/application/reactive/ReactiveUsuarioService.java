package com.miproyecto.demo.application.reactive;

import com.miproyecto.demo.infrastructure.adapter.in.web.reactive.UsuarioReactiveResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

@Service
public class ReactiveUsuarioService {
    public Mono<UsuarioReactiveResponse> buscarPorId(Long id) {

        return Mono.just(
                        new UsuarioReactiveResponse(
                                id,
                                "Usuario " + id,
                                "usuario" + id + "@mail.com"
                        )
                )
                .filter(usuario -> usuario.getId() > 0)
                .switchIfEmpty(
                        Mono.error(
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Usuario no encontrado"
                                )
                        )
                );
    }
}
