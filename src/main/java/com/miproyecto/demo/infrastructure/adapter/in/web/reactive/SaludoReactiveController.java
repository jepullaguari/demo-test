package com.miproyecto.demo.infrastructure.adapter.in.web.reactive;


import com.miproyecto.demo.application.reactive.ReactiveUsuarioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/reactivo")
public class SaludoReactiveController {

    private final ReactiveUsuarioService reactiveUsuarioService;

    public SaludoReactiveController(ReactiveUsuarioService reactiveUsuarioService) {
        this.reactiveUsuarioService = reactiveUsuarioService;
    }

    @GetMapping("/saludo")
    public Mono<String> saludo(){
        return Mono.just("Hola desde WebFlux");
    }

    @GetMapping("/saludo-mayuscula")
    public Mono<String> saludoMayuscula(){
        return Mono.just("hola jose")
                .map(texto -> texto.toUpperCase());
    }

    @GetMapping("/usuario")
    public Mono<UsuarioReactiveResponse> usuario(){
        return Mono.just(
                new UsuarioReactiveResponse(
                        1L,
                        "Jose",
                        "jose@gmail.com"
                )
        );
    }

    @GetMapping("/usuarios")
    public Flux<UsuarioReactiveResponse> usuarios() {
        return Flux.just(
                new UsuarioReactiveResponse(1L, "Jose", "jose@mail.com"),
                new UsuarioReactiveResponse(2L, "Ana", "ana@mail.com"),
                new UsuarioReactiveResponse(3L, "Luis", "luis@mail.com")
        );
    }

    @GetMapping("/usuarios-mayuscula")
    public Flux<UsuarioReactiveResponse> usuariosMayuscula() {
        return Flux.just(
                        new UsuarioReactiveResponse(1L, "Jose", "jose@mail.com"),
                        new UsuarioReactiveResponse(2L, "Ana", "ana@mail.com"),
                        new UsuarioReactiveResponse(3L, "Luis", "luis@mail.com")
                )
                .map(usuario -> new UsuarioReactiveResponse(
                        usuario.getId(),
                        usuario.getNombre().toUpperCase(),
                        usuario.getCorreo()
                ));
    }

    @GetMapping("/usuarios/{id}")
    public Mono<UsuarioReactiveResponse> usuarioPorId(
            @PathVariable Long id
    ) {

        return Mono.just(
                new UsuarioReactiveResponse(
                        id,
                        "Usuario " + id,
                        "usuario" + id + "@mail.com"
                )
        );
    }

    @GetMapping("/usuarios/{id}/validado")
    public Mono<UsuarioReactiveResponse> usuarioValidado(
            @PathVariable Long id
    ) {

        return Mono.just(
                        new UsuarioReactiveResponse(
                                id,
                                "Usuario " + id,
                                "usuario" + id + "@mail.com"
                        )
                )
                .filter(usuario -> usuario.getId() > 0);
    }


    @GetMapping("/usuarios/{id}/validado-error")
    public Mono<UsuarioReactiveResponse> usuarioValidadoError(
            @PathVariable Long id
    ) {

        return Mono.just(
                        new UsuarioReactiveResponse(
                                id,
                                "Usuario " + id,
                                "usuario" + id + "@mail.com"
                        )
                )
                .filter(usuario -> usuario.getId() > 0)
                .switchIfEmpty(
                        Mono.error(new RuntimeException("Usuario no encontrado"))
                );
    }

    @GetMapping("/usuarios/{id}/validado-404")
    public Mono<UsuarioReactiveResponse> usuarioValidado404(
            @PathVariable Long id
    ) {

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

    @GetMapping("/error-controlado")
    public Mono<String> errorControlado() {
        return Mono.<String>error(new RuntimeException("Falló algo"))
                .onErrorResume(error -> Mono.just("Respuesta alternativa"));
    }

    @GetMapping("/usuarios/{id}/service")
    public Mono<UsuarioReactiveResponse> usuarioDesdeService(@PathVariable Long id) {
        return reactiveUsuarioService.buscarPorId(id);
    }
}
