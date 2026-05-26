package com.example.parcialtemplate.DTO.Response;

import com.example.parcialtemplate.Model.Enum.MagicArticleType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MagicProviderResponse {
    private UUID id;
    private String name;
    private MagicArticleType type;
}
