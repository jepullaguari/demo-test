package com.miproyecto.demo.infrastructure.adapter.in.web.response;

import java.util.List;

public class MeResponse {

    private String username;
    private List<String> roles;

    public MeResponse(String username, List<String> roles){
        this.username = username;
        this.roles = roles;
    }

    public String getUsername() {
        return username;
    }

    public List<String> getRoles() {
        return roles;
    }
}
