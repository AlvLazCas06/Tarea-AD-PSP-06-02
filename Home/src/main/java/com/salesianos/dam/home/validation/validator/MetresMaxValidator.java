package com.salesianos.dam.home.validation.validator;

import com.salesianos.dam.home.exception.OutOfRangeException;
import com.salesianos.dam.home.validation.annotation.MetresMax;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MetresMaxValidator implements ConstraintValidator<MetresMax, Integer> {

    private int metroCuadradosMax;

    @Override
    public void initialize(MetresMax constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
        metroCuadradosMax = constraintAnnotation.metrosCuadradosMax();
    }

    @Override
    public boolean isValid(Integer metres, ConstraintValidatorContext constraintValidatorContext) {
        return metres != null && metres < metroCuadradosMax;
    }
}
