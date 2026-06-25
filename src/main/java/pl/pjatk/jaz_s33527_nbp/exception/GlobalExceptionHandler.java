package pl.pjatk.jaz_s33527_nbp.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(HttpClientErrorException.class)
    public ResponseEntity<String> handleNbpClientErrors(HttpClientErrorException ex) {
        return ResponseEntity.status(ex.getStatusCode()).body("Błąd klienta API NBP: " + ex.getStatusText());
    }

    @ExceptionHandler(HttpServerErrorException.class)
    public ResponseEntity<String> handleNbpServerErrors(HttpServerErrorException ex) {
        return ResponseEntity.status(ex.getStatusCode()).body("Problem po stronie serwera NBP: " + ex.getStatusText());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneralExceptions(Exception ex) {
        return ResponseEntity.internalServerError().body("Wystąpił nieoczekiwany błąd: " + ex.getMessage());
    }
}
