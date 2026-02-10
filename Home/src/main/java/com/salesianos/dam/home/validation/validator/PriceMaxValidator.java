package com.salesianos.dam.home.validation.validator;

import com.salesianos.dam.home.exception.OutOfRangeException;
import com.salesianos.dam.home.validation.annotation.PriceMax;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PriceMaxValidator implements ConstraintValidator<PriceMax, Double> {

    private int priceMax;

    @Override
    public void initialize(PriceMax constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
        priceMax = constraintAnnotation.precioMax();
    }

    @Override
    public boolean isValid(Double price, ConstraintValidatorContext constraintValidatorContext) {
        return price != null && price < priceMax;
    }
}
