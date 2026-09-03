package com.hackathon.claimsfraud.exception;

import com.hackathon.claimsfraud.dto.FieldErrorDto;
import lombok.Getter;
import java.util.List;

@Getter
public class BusinessValidationException extends RuntimeException {
    private final List<FieldErrorDto> errors;

    public BusinessValidationException(String message) {
        super(message);
        this.errors = null;
    }

    public BusinessValidationException(String message, List<FieldErrorDto> errors) {
        super(message);
        this.errors = errors;
    }
}
