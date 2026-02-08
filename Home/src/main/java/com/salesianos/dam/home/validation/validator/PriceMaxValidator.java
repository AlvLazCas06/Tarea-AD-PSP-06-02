package com.salesianos.dam.home.validation.validator;

import com.salesianos.dam.home.exception.OutOfRangeException;
import com.salesianos.dam.home.validation.annotation.PriceMax;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PriceMaxValidator implements ConstraintValidator<PriceMax, Double> {

    @Override
    public boolean isValid(Double price, ConstraintValidatorContext constraintValidatorContext) {
        if (price != null && price > 1_000_000) {
            throw new OutOfRangeException();
        }
        return true;
    }
}
