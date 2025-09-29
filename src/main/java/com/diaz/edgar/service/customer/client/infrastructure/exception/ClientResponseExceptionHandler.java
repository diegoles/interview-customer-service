/**
 *
 */
package com.diaz.edgar.service.customer.client.infrastructure.exception;

import java.time.LocalDateTime;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import com.diaz.edgar.service.customer.client.application.exception.ClientNotFoundException;
import com.diaz.edgar.service.customer.client.application.exception.ClientValidationException;
import com.diaz.edgar.service.customer.client.domain.model.ClientExceptionResponse;

/**
 * @author Edgar Diaz
 */
@RestControllerAdvice
public class ClientResponseExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(Exception.class)
    public final ResponseEntity<ClientExceptionResponse> manageAllExceptions(Exception ex,
        WebRequest request) {

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(ClientExceptionResponse.builder().date(LocalDateTime.now()).message(ex.getMessage())
                .detail(request.getDescription(Boolean.FALSE)).build());
    }

    @ExceptionHandler(ClientNotFoundException.class)
    public final ResponseEntity<ClientExceptionResponse> manageClientFoundException(
        ClientNotFoundException ex, WebRequest request) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(ClientExceptionResponse.builder().date(LocalDateTime.now()).message(ex.getMessage())
                .detail(request.getDescription(Boolean.FALSE)).build());
    }

    @ExceptionHandler(ClientValidationException.class)
    public ResponseEntity<ClientExceptionResponse> handleValidationException(
        ClientValidationException ex, WebRequest request) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .body(ClientExceptionResponse.builder().date(LocalDateTime.now()).message(ex.getMessage())
                .detail(request.getDescription(Boolean.FALSE)).details(ex.getErrors()).build());
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
        HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        return ResponseEntity.badRequest()
            .body(ClientExceptionResponse.builder().date(LocalDateTime.now()).message(ex.getMessage())
                .detail(request.getDescription(Boolean.FALSE)).build());
    }
}
