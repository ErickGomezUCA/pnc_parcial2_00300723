package com.example.parcialtemplate.Service;

import com.example.parcialtemplate.DTO.Request.MagicProviderRequest;
import com.example.parcialtemplate.DTO.Response.MagicProviderResponse;

import java.util.UUID;

public interface MagicProviderService {
    MagicProviderResponse createProvider(MagicProviderRequest provider);

    MagicProviderResponse getProviderById(UUID id);

    MagicProviderResponse updateProvider(UUID id, MagicProviderRequest provider);

    void deleteProvider(UUID id);
}
