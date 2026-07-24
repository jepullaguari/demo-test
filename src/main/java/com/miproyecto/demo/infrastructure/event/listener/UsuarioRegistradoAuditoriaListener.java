package com.miproyecto.demo.infrastructure.event.listener;

import com.miproyecto.demo.domain.event.UsuarioRegistradoEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class UsuarioRegistradoAuditoriaListener {

    @EventListener
    public void manejar(UsuarioRegistradoEvent event) {
        log.info(
                "AUDITORIA_USUARIO_REGISTRADO usuarioId={} username={} correo={}",
                event.getUsuarioId(),
                event.getUsername(),
                event.getCorreo()
        );
    }
}
