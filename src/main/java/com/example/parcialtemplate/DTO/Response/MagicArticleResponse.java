package com.example.parcialtemplate.DTO.Response;

import com.example.parcialtemplate.Model.Enum.MagicArticleType;
import com.example.parcialtemplate.Model.MagicProvider;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MagicArticleResponse {
    private UUID id;
    private String name;
    private MagicArticleType type;
    private float price;
    private MagicProvider provider;
}
