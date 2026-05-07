package com.prueba.prueba.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ResourceGenericException extends RuntimeException {

    private final HttpStatus httpStatus;

    public ResourceGenericException(HttpStatus httpStatus, String message) {
        super(message);
        this.httpStatus = httpStatus;
    }
}
