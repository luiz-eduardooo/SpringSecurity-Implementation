package com.projeto.security.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<String> exceptionUser(UserAlreadyExistsException ex){
        return ResponseEntity.status(409).body(ex.getMessage());
    }
    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<String> exceptionUsernameNotFound(UsernameNotFoundException ex){
        return ResponseEntity.status(404).body(ex.getMessage());
    }
    @ExceptionHandler(PlanoNaoEncontradoException.class)
    public ResponseEntity<String> exceptionPlanNotFound(PlanoNaoEncontradoException ex){
        return ResponseEntity.status(404).body(ex.getMessage());
    }
    @ExceptionHandler(UsuarioNaoEncontradoException.class)
    public ResponseEntity<String> exceptionUserNotFound(UsuarioNaoEncontradoException ex){
        return ResponseEntity.status(404).body(ex.getMessage());
    }
    @ExceptionHandler(UserDistinctException.class)
    public ResponseEntity<String> exceptionUserDistinct(UserDistinctException ex){
        return ResponseEntity.status(409).body(ex.getMessage());
    }
}
