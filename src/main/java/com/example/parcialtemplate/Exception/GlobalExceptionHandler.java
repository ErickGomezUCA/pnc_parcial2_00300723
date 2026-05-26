package com.example.parcialtemplate.Exception;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad request");
    }

    @ExceptionHandler(MagicArticleNotFound.class)
    public ResponseEntity<String> magicArticleNotFound(MagicArticleNotFound ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Magic Article not found");
    }

    @ExceptionHandler(MagicProviderNotFound.class)
    public ResponseEntity<String> magicArticleNotFound(MagicProviderNotFound ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Magic Provider not found");
    }

    @ExceptionHandler(MagicArticleAlreadyExistsException.class)
    public ResponseEntity<String> magicArticleAlreadyExists(MagicArticleAlreadyExistsException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body("Magic Article already exists");
    }

    @ExceptionHandler(InvalidMagicTypeException.class)
    public ResponseEntity<String> invalidMagicType(InvalidMagicTypeException ex) {
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body("Invalid magic types");
    }

    @ExceptionHandler(MagicProviderWithArticlesException.class)
    public ResponseEntity<String> magicProviderWithArticles(MagicProviderWithArticlesException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body("Magic Provider has related articles");
    }
}
