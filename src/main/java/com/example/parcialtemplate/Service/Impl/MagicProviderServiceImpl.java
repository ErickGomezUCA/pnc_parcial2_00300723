package com.example.parcialtemplate.Service.Impl;

import com.example.parcialtemplate.DTO.Request.MagicProviderRequest;
import com.example.parcialtemplate.DTO.Response.MagicProviderResponse;
import com.example.parcialtemplate.Exception.MagicProviderNotFound;
import com.example.parcialtemplate.Exception.MagicProviderWithArticlesException;
import com.example.parcialtemplate.Mapper.MagicProviderMapper;
import com.example.parcialtemplate.Model.MagicProvider;
import com.example.parcialtemplate.Repository.MagicProviderRepository;
import com.example.parcialtemplate.Service.MagicProviderService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class MagicProviderServiceImpl implements MagicProviderService {
    private final MagicProviderRepository magicProviderRepository;
    private final MagicProviderMapper magicProviderMapper;

    @Override
    public MagicProviderResponse createProvider(MagicProviderRequest provider) {
        MagicProvider magicProviderModel = MagicProvider.builder()
                .name(provider.getName())
                .type(provider.getType())
                .build();

        MagicProvider saved = magicProviderRepository.save(magicProviderModel);
        return magicProviderMapper.toResponse(saved);
    }

    @Override
    public MagicProviderResponse getProviderById(UUID id) {
        MagicProvider providerFound = magicProviderRepository.findById(id).orElseThrow(() -> new MagicProviderNotFound(id));
        return magicProviderMapper.toResponse(providerFound);
    }

    @Override
    public MagicProviderResponse updateProvider(UUID id, MagicProviderRequest provider) {
        magicProviderRepository.findById(id).orElseThrow(() -> new MagicProviderNotFound(id));
        MagicProvider providerToUpdate = MagicProvider.builder()
                .id(id)
                .name(provider.getName())
                .type(provider.getType())
                .build();

        MagicProvider updatedProvider = magicProviderRepository.save(providerToUpdate);
        return magicProviderMapper.toResponse(updatedProvider);
    }

    @Override
    public void deleteProvider(UUID id) {
        MagicProvider providerFound = magicProviderRepository.findById(id).orElseThrow(() -> new MagicProviderNotFound(id));

        if (!providerFound.getArticles().isEmpty()) {
            throw new MagicProviderWithArticlesException(providerFound.getId());
        }


        magicProviderRepository.deleteById(id);
    }
}
