package com.example.parcialtemplate.DTO.Request;

import com.example.parcialtemplate.Model.Enum.MagicArticleType;
import com.example.parcialtemplate.Model.MagicProvider;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MagicArticleRequest {
    @NotBlank(message = "Name is required")
    private String name;
    private MagicArticleType type;
    @Min(0)
    private float price;
    private MagicProvider provider;
}
