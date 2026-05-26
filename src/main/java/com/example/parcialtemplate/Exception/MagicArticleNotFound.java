package com.example.parcialtemplate.Exception;

import java.util.UUID;

public class MagicArticleNotFound extends RuntimeException {
    public MagicArticleNotFound(UUID id) {
        super("Magic Article with " + id + " is not found.");
    }
}
