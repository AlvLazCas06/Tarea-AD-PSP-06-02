package com.salesianos.dam.home.validation.validator;

import com.salesianos.dam.home.exception.OutOfRangeException;
import com.salesianos.dam.home.validation.annotation.MetresMax;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MetresMaxValidator implements ConstraintValidator<MetresMax, Integer> {
    @Override
    public boolean isValid(Integer metres, ConstraintValidatorContext constraintValidatorContext) {
        if (metres != null && metres > 1_000_000) {
            throw new OutOfRangeException();
        }
        return true;
    }
}
