package com.example.parcialtemplate.Exception;

import java.util.UUID;

public class MagicProviderWithArticlesException extends RuntimeException {
    public MagicProviderWithArticlesException(UUID id) {
        super(
                "Provider with ID: " + id + " has related articles"
        );
    }
}
