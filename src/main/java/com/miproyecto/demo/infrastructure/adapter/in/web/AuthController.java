package com.miproyecto.demo.infrastructure.adapter.in.web;


import com.miproyecto.demo.infrastructure.adapter.in.web.request.AuthRequest;
import com.miproyecto.demo.infrastructure.adapter.in.web.response.AuthResponse;
import com.miproyecto.demo.infrastructure.adapter.in.web.request.RegisterRequest;
import com.miproyecto.demo.infrastructure.adapter.in.web.response.MeResponse;
import com.miproyecto.demo.infrastructure.adapter.in.web.response.MensajeResponse;
import com.miproyecto.demo.infrastructure.security.JwtService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

import com.miproyecto.demo.application.auth.RegistrarUsuarioCommand;
import com.miproyecto.demo.application.auth.RegistrarUsuarioResult;
//
import com.miproyecto.demo.domain.port.in.auth.RegistrarUsuarioUseCase;


@Slf4j
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RegistrarUsuarioUseCase registrarUsuarioUseCase;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService,
                          RegistrarUsuarioUseCase registrarUsuarioUseCase) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.registrarUsuarioUseCase = registrarUsuarioUseCase;
    }

     @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody AuthRequest authRequest){

         log.info("Solicitud de login recibida para username={}", authRequest.getUsername());

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    authRequest.getUsername(),
                    authRequest.getPassword()
                )
        );

        String token = jwtService.generateToken(authRequest.getUsername());
         log.info("Login exitoso para username={}", authRequest.getUsername());
        return new AuthResponse(token);
    }

    @PostMapping("/register")
    public MensajeResponse register(@Valid @RequestBody RegisterRequest request) {

        log.info("Solicitud de registro recibida para username={}", request.getUsername());

        RegistrarUsuarioCommand command = new RegistrarUsuarioCommand(
                request.getNombre(),
                request.getCorreo(),
                request.getUsername(),
                request.getPassword()
        );

        RegistrarUsuarioResult result = registrarUsuarioUseCase.registrar(command);

        return new MensajeResponse(result.getMensaje());
    }

    @GetMapping("/me")
    public MeResponse me(Authentication authentication) {

        log.debug("Consultando información del usuario autenticado username={}", authentication.getName());
        
        String username = authentication.getName();

        var roles = authentication.getAuthorities()
                .stream()
                .map(authority -> authority.getAuthority())
                .toList();

        return new MeResponse(username, roles);
    }
}
