package com.example.parcialtemplate.Exception;

public class MagicArticleBadRequestException extends RuntimeException {
    public MagicArticleBadRequestException(String field, String value) {
        super("Field: " + field + " has incorrect request format. Current value: " + value);
    }

    public MagicArticleBadRequestException(String field, float value) {
        super("Field: " + field + " has incorrect request format. Current value: " + value);
    }
}
