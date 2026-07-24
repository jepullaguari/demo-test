package com.miproyecto.demo.domain.specification;

import com.miproyecto.demo.domain.exception.BadRequestException;
import com.miproyecto.demo.domain.model.Usuario;


import java.util.List;

public class UsuarioRegistroValidator {

    private final List<Specification<Usuario>> specifications;

    public UsuarioRegistroValidator() {
        this.specifications = List.of(
                new UsernameValidoSpecification()
        );
    }

    public void validar(Usuario usuario) {
        for (Specification<Usuario> specification : specifications) {
            if (!specification.isSatisfiedBy(usuario)) {
                throw new BadRequestException(specification.getErrorMessage());
            }
        }
    }
}