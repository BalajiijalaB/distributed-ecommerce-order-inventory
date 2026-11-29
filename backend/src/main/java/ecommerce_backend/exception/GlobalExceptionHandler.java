package ecommerce_backend.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.http.ResponseEntity;
import org.springframework.dao.DataIntegrityViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDatabaseError(DataIntegrityViolationException e) {

        ErrorResponse error = new ErrorResponse(
                409,
                "This record is referenced by other records and cannot be deleted"
        );

        return ResponseEntity.status(409).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception e) {

        ErrorResponse error = new ErrorResponse(
                500,
                "Something went wrong"
        );

        return ResponseEntity.status(500).body(error);
    }
    @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException e) {

        ErrorResponse error = new ErrorResponse(
            404,
            e.getMessage()
        );

        return ResponseEntity.status(404).body(error);
    }
}