package com.karson.common.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class AsmrException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public AsmrException() {}

    public AsmrException(String message) {
        super(message);
    }


    public AsmrException(ExceptionCodeEnum exceptionCodeEnum) {
    }
}