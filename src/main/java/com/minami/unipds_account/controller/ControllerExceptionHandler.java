package com.minami.unipds_account.controller;

import com.minami.unipds_account.dto.ErrorDto;
import com.minami.unipds_account.exception.InvalidAccountException;
import com.minami.unipds_account.exception.InvalidTransferException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(exception = InvalidTransferException.class)
    public ResponseEntity<ErrorDto> invalidTransferException(InvalidTransferException ex) {
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body(new ErrorDto(ex.getMessage()));
    }

    @ExceptionHandler(exception = InvalidAccountException.class)
    public ResponseEntity<ErrorDto> invalidAccountException(InvalidAccountException ex) {
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body(new ErrorDto(ex.getMessage()));
    }
}
