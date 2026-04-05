package com.sgic.mappertest.exceptionHandler;

import com.sgic.mappertest.dto.responseDTO.MessageDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public MessageDTO handleNotFound(RuntimeException ex) {
        return new MessageDTO(ex.getMessage());
    }


}
