package com.miproyecto.demo.domain.specification;

import com.miproyecto.demo.domain.model.Usuario;

public class UsernameValidoSpecification implements Specification<Usuario> {

    @Override
    public boolean isSatisfiedBy(Usuario usuario) {
        return usuario.getUsername() != null
                && usuario.getUsername().length() >= 4;
    }

    @Override
    public String getErrorMessage() {
        return "El username debe tener al menos 4 caracteres";
    }
}

