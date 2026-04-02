package com.postwork.formulavault.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

public class ProcessingTimeValidator implements ConstraintValidator<ProcessingTimeFormat, String> {

    private static final Pattern PROCESSING_TIME_PATTERN =
            Pattern.compile("^\\d{1,4}\\s+minutes$", Pattern.CASE_INSENSITIVE);

    @Override
    public void initialize(ProcessingTimeFormat constraintAnnotation) {
        // No initialization needed
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return true; // Let @NotBlank handle null/blank validation
        }
        return PROCESSING_TIME_PATTERN.matcher(value.trim()).matches();
    }
}