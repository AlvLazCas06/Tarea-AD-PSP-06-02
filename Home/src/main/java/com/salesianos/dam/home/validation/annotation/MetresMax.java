package com.salesianos.dam.home.validation.annotation;

import com.salesianos.dam.home.validation.validator.MetresMaxValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = MetresMaxValidator.class)
@Documented
public @interface MetresMax {

    String message() default "Los metros han sido excedido";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

    int metrosCuadradosMax();

}
