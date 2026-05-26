package com.example.parcialtemplate.Exception;

import com.example.parcialtemplate.Model.Enum.MagicArticleType;

public class InvalidMagicTypeException extends RuntimeException {
    public InvalidMagicTypeException(MagicArticleType type1, MagicArticleType type2) {
        super(
                "Magic types do not match: Type 1: " + type1 + ". Type 2: " + type2
        );
    }
}
