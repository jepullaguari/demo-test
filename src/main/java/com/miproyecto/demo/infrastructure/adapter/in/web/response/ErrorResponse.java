package com.miproyecto.demo.infrastructure.adapter.in.web.response;

import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ErrorResponse {

    private String mensaje;
    private Map<String, String> errores;
}
