package net.chaimae.beneficiaryservice.common.exceptions;

import org.axonframework.commandhandling.CommandExecutionException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({
            InvalidRibException.class,
            IllegalArgumentException.class
    })
    public ResponseEntity<Map<String, String>> handleBusinessException(
            RuntimeException exception) {

        return ResponseEntity.badRequest().body(
                Map.of(
                        "error", exception.getMessage()
                )
        );
    }

    @ExceptionHandler(CommandExecutionException.class)
    public ResponseEntity<Map<String, String>> handleCommandException(
            CommandExecutionException exception) {

        String message = exception.getMessage();

        if (message == null) {
            message = "Command execution failed";
        }

        // Business errors propagated through Axon
        if (message.contains("Invalid RIB")
                || message.contains("is required")) {

            return ResponseEntity.badRequest().body(
                    Map.of("error", message)
            );
        }

        return ResponseEntity.status(
                HttpStatus.INTERNAL_SERVER_ERROR
        ).body(
                Map.of("error", "Command execution failed")
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(
            MethodArgumentNotValidException exception) {

        Map<String, String> errors = new HashMap<>();

        exception.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        errors.put(
                                error.getField(),
                                error.getDefaultMessage()
                        )
                );

        return ResponseEntity.badRequest().body(errors);
    }
}