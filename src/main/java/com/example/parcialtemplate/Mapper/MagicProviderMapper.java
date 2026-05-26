package com.example.parcialtemplate.Mapper;

import com.example.parcialtemplate.DTO.Response.MagicProviderResponse;
import com.example.parcialtemplate.Model.MagicProvider;
import org.springframework.stereotype.Component;

@Component
public class MagicProviderMapper {
    public MagicProviderResponse toResponse(MagicProvider provider) {
        return MagicProviderResponse.builder()
                .id(provider.getId())
                .name(provider.getName())
                .type(provider.getType())
                .build();
    }
}
