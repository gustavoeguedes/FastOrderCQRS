//package com.gustavoeguedes.FastOrderCQRS_write_service.exceptions;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.validation.FieldError;
//import org.springframework.web.bind.MethodArgumentNotValidException;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//
//import java.time.LocalDateTime;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//@RestControllerAdvice
//public class GlobalExceptionHandler {
//
//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<Map<String, Object>> handleValidationException(MethodArgumentNotValidException ex) {
//
//        // Coleta todos os erros de campo em uma lista de Maps
//        List<Map<String, String>> errors = ex.getBindingResult()
//                .getFieldErrors()
//                .stream()
//                .map(error -> {
//                    Map<String, String> err = new HashMap<>();
//                    err.put("field", error.getField());
//                    err.put("message", error.getDefaultMessage());
//                    return err;
//                })
//                .collect(Collectors.toList());
//
//        // Corpo de resposta padronizado
//        Map<String, Object> body = new HashMap<>();
//        body.put("timestamp", LocalDateTime.now());
//        body.put("status", HttpStatus.BAD_REQUEST.value());
//        body.put("error", HttpStatus.BAD_REQUEST.getReasonPhrase());
//        body.put("message", "Validation failed for one or more fields");
//        body.put("errors", errors);
//
//        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
//    }
//
//    @ExceptionHandler(ResourceAlreadyExistsException.class)
//    public ResponseEntity<Map<String, Object>> handleResourceExists(ResourceAlreadyExistsException ex) {
//        Map<String, Object> body = new HashMap<>();
//        body.put("timestamp", LocalDateTime.now());
//        body.put("status", HttpStatus.CONFLICT.value());
//        body.put("error", HttpStatus.CONFLICT.getReasonPhrase());
//        body.put("message", ex.getMessage());
//
//        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
//    }
//
//}
