package com.salesianos.dam.home.validation.annotation;

import com.salesianos.dam.home.validation.validator.PriceMaxValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PriceMaxValidator.class)
@Documented
public @interface PriceMax {

    String message() default "El precio ha sido excedido";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

    int precioMax();

}
