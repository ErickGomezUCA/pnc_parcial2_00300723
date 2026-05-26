package com.example.parcialtemplate.Exception;

import java.util.UUID;

public class MagicProviderNotFound extends RuntimeException {
    public MagicProviderNotFound(UUID id) {
        super("Magic Provider with " + id + " is not found.");
    }
}
