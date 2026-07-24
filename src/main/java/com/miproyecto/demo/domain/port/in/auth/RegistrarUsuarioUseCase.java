package com.miproyecto.demo.domain.port.in.auth;


import com.miproyecto.demo.application.auth.RegistrarUsuarioCommand;
import com.miproyecto.demo.application.auth.RegistrarUsuarioResult;

public interface RegistrarUsuarioUseCase {

    RegistrarUsuarioResult  registrar(RegistrarUsuarioCommand  request);
}
