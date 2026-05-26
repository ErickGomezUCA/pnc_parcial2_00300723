package com.example.parcialtemplate.Service.Impl;

import com.example.parcialtemplate.DTO.Request.MagicArticleRequest;
import com.example.parcialtemplate.DTO.Response.MagicArticleResponse;
import com.example.parcialtemplate.Exception.*;
import com.example.parcialtemplate.Mapper.MagicArticleMapper;
import com.example.parcialtemplate.Model.Enum.MagicArticleType;
import com.example.parcialtemplate.Model.MagicArticle;
import com.example.parcialtemplate.Repository.MagicArticleRepository;
import com.example.parcialtemplate.Service.MagicArticleService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
public class MagicArticleServiceImpl implements MagicArticleService {
    private final MagicArticleRepository magicArticleRepository;
    private final MagicArticleMapper magicArticleMapper;

    @Override
    public MagicArticleResponse createArticle(MagicArticleRequest article) {
        MagicArticle magicArticleModel = MagicArticle.builder()
                .name(article.getName())
                .type(article.getType())
                .price(article.getPrice())
                .provider(article.getProvider())
                .build();

        Optional<MagicArticle> alreadyExistingArticle = magicArticleRepository.findByName(magicArticleModel.getName());

        if (alreadyExistingArticle.isPresent()) { // Business logic 1: Unique name
            throw new MagicArticleAlreadyExistsException(magicArticleModel.getName());
        }

        if (magicArticleModel.getPrice() <= 0) { // Business logic 2: Valid price
            throw new MagicArticleBadRequestException("price", magicArticleModel.getPrice());
        }

        if (magicArticleModel.getType() == magicArticleModel.getProvider().getType()) { // Business logic 3: Types must match between article and provider
            throw new InvalidMagicTypeException(magicArticleModel.getType(), magicArticleModel.getProvider().getType());
        }

        MagicArticle saved = magicArticleRepository.save(magicArticleModel);
        return magicArticleMapper.toResponse(saved);
    }

    @Override
    public List<MagicArticleResponse> getArticles(MagicArticleType type) {
        List<MagicArticle> result = new ArrayList<>();

        if (type != null) {
            result = magicArticleRepository.findAllByType(type);
        }

        List<MagicArticleResponse> response = new ArrayList<>();

        result.forEach((MagicArticle e) -> {
            response.add(magicArticleMapper.toResponse(e));
        });

        return response;
    }

    @Override
    public MagicArticleResponse getArticleById(UUID id) {
        MagicArticle articleFound = magicArticleRepository.findById(id).orElseThrow(() -> new MagicArticleNotFound(id));
        return magicArticleMapper.toResponse(articleFound);
    }

    @Override
    public MagicArticleResponse updateArticle(UUID id, MagicArticleRequest article) {
        magicArticleRepository.findById(id).orElseThrow(() -> new MagicProviderNotFound(id));
        MagicArticle articleToUpdate = MagicArticle.builder()
                .id(id)
                .name(article.getName())
                .type(article.getType())
                .build();

        Optional<MagicArticle> alreadyExistingArticle = magicArticleRepository.findByName(articleToUpdate.getName());

        if (alreadyExistingArticle.isPresent()) { // Business logic 1: Unique name
            throw new MagicArticleAlreadyExistsException(articleToUpdate.getName());
        }

        if (articleToUpdate.getType() == articleToUpdate.getProvider().getType()) { // Business logic 3: Types must match between article and provider
            throw new InvalidMagicTypeException(articleToUpdate.getType(), articleToUpdate.getProvider().getType());
        }

        MagicArticle updatedProvider = magicArticleRepository.save(articleToUpdate);
        return magicArticleMapper.toResponse(updatedProvider);
    }

    @Override
    public void deleteArticle(UUID id) {
        magicArticleRepository.findById(id).orElseThrow(() -> new MagicProviderNotFound(id));
        magicArticleRepository.deleteById(id);
    }
}
