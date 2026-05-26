package com.example.parcialtemplate.Exception;

public class MagicArticleAlreadyExistsException extends RuntimeException {
    public MagicArticleAlreadyExistsException(String name) {
        super("Magic Article with name: " + name + " already exists.");
    }
}
