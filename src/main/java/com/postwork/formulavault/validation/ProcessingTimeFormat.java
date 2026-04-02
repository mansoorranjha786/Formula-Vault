package com.postwork.formulavault.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Constraint(validatedBy = ProcessingTimeValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ProcessingTimeFormat {

    String message() default "Processing time must follow the format '<number> minutes' (e.g., '35 minutes', '120 minutes')";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}