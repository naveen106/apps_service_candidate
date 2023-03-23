package com.koinworx.candidate.exception;

import com.koinworx.candidate.helper.ErrorResponse;
import com.mongodb.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST)
class BadRequestException extends RuntimeException {
  // custom exception class with BAD REQUEST status
}

@ResponseStatus(value = HttpStatus.NOT_FOUND)
class NotFoundException extends RuntimeException {
  // custom exception class with NOT FOUND status
}

@ControllerAdvice
public class ExceptionController {
  @ExceptionHandler(BadRequestException.class)
  public ResponseEntity<ErrorResponse> handleBadRequestException(BadRequestException ex) {
    ErrorResponse error = new ErrorResponse();
    error.setErrorCode(HttpStatus.BAD_REQUEST.value());
    error.setErrorMessage(ex.getMessage());
    error.setErrorDetails("Bad Request. Please send data in correct way.");
    return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
  }
  
  @ExceptionHandler(NotFoundException.class)
  public ResponseEntity<ErrorResponse> handleNotFoundException(NotFoundException ex) {
    ErrorResponse error = new ErrorResponse();
    error.setErrorCode(HttpStatus.NOT_FOUND.value());
    error.setErrorMessage(ex.getMessage());
    error.setErrorDetails("Not Found.");
    return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
  }
  
  @ExceptionHandler(NullPointerException.class)
  public ResponseEntity<ErrorResponse> handleNullPointerException(NullPointerException ex) {
    ErrorResponse error = new ErrorResponse();
    error.setErrorCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
    error.setErrorMessage(ex.getMessage());
    error.setErrorDetails("Null pointer Exception.");
    return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
  }
  
  @ExceptionHandler(DuplicateKeyException.class)
  public ResponseEntity<ErrorResponse> handleDuplicateKeyException(DuplicateKeyException ex) {
    ErrorResponse error = new ErrorResponse();
    error.setErrorCode(HttpStatus.CONFLICT.value());
    error.setErrorMessage(ex.getMessage());
    error.setErrorDetails("Duplicate Key Exception. Cannot save documents with duplicate IDs.");
    return new ResponseEntity<>(error, HttpStatus.CONFLICT);
  }
  
  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> handleException(Exception ex) {
    ErrorResponse error = new ErrorResponse();
    error.setErrorCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
    error.setErrorMessage(ex.getMessage());
    error.setErrorDetails("An error occurred while processing the request.");
    return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
  }
}

