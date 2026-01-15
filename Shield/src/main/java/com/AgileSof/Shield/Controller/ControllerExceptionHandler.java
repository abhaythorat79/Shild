package com.AgileSof.Shield.Controller;

import com.AgileSof.Shield.Dto.ResponseDTO;
import com.AgileSof.Shield.exception.shieldException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class ControllerExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(shieldException.class)
    public ResponseEntity<?> libraryManagementException(shieldException libraryManagementException) {
        return ResponseEntity.internalServerError().body(new ResponseDTO(libraryManagementException.getCode(),
                libraryManagementException.getResponseErrorDtoList(), libraryManagementException.getMessage()));
    }

}



