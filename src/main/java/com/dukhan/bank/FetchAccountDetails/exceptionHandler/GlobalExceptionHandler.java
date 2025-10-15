package com.dukhan.bank.FetchAccountDetails.exceptionHandler;

import com.dukhan.bank.FetchAccountDetails.dto.ApiResponse;
import com.dukhan.bank.FetchAccountDetails.dto.Status;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleResourceNotFound(ResourceNotFoundException ex) {
        Status status = new Status("000404", ex.getMessage());
        return new ResponseEntity<>(new ApiResponse<>(status, null), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGenericException(Exception ex) {
        Status status = new Status("000500", "Internal Server Error");
        return new ResponseEntity<>(new ApiResponse<>(status, null), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // Optionally, handle other specific exceptions like MethodArgumentNotValidException, etc.
}