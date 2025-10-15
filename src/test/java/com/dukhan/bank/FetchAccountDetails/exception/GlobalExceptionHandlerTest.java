package com.dukhan.bank.FetchAccountDetails.exception;

import com.dukhan.bank.FetchAccountDetails.dto.ApiResponse;
import com.dukhan.bank.FetchAccountDetails.dto.Status;
import com.dukhan.bank.FetchAccountDetails.exceptionHandler.GlobalExceptionHandler;
import com.dukhan.bank.FetchAccountDetails.exceptionHandler.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void handleResourceNotFound_returnsNotFound() {
        ResourceNotFoundException ex = new ResourceNotFoundException("Resource missing");

        ResponseEntity<ApiResponse<Object>> response = handler.handleResourceNotFound(ex);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("000404", response.getBody().getStatus().getCode());
        assertEquals("Resource missing", response.getBody().getStatus().getDescription());
        assertNull(response.getBody().getData());
    }

    @Test
    void handleGenericException_returnsInternalServerError() {
        Exception ex = new Exception("Generic error");

        ResponseEntity<ApiResponse<Object>> response = handler.handleGenericException(ex);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("000500", response.getBody().getStatus().getCode());
        assertEquals("Internal Server Error", response.getBody().getStatus().getDescription());
        assertNull(response.getBody().getData());
    }
}