package com.example.parcialtemplate.DTO.Request;

import com.example.parcialtemplate.Model.Enum.MagicArticleType;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MagicProviderRequest {
    @NotBlank(message = "Name is required")
    private String name;
    private MagicArticleType type;
}
