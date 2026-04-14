package com.example.session08_it210_bai3.custom_validate;


import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidatorWithdraw implements ConstraintValidator<Annotation, Long> {
    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        return value >= 50000 && value <= 100000;
    }
}