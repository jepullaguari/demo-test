package com.miproyecto.demo.infrastructure.adapter.in.web;

import com.miproyecto.demo.infrastructure.adapter.in.web.response.MensajeResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {

    @GetMapping("/admin/panel")
    public MensajeResponse panel() {
        return new MensajeResponse("Acceso permitido al panel de administrador");
    }
}
