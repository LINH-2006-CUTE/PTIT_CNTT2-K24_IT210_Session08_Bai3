package com.example.session08_it210_bai3.custom_validate;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = {ValidatorWithdraw.class})
public @interface Annotation {
    String message() default "Số tiền rút phải lớn hơn 50000 VNĐ và là bội số của 10000 VNĐ";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}