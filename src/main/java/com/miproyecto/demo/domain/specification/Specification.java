package com.miproyecto.demo.domain.specification;

public interface Specification<T> {

    boolean isSatisfiedBy(T candidate);

    String getErrorMessage();
}