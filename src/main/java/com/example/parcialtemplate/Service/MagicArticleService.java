package com.example.parcialtemplate.Service;

import com.example.parcialtemplate.DTO.Request.MagicArticleRequest;
import com.example.parcialtemplate.DTO.Response.MagicArticleResponse;
import com.example.parcialtemplate.Model.Enum.MagicArticleType;

import java.util.List;
import java.util.UUID;


public interface MagicArticleService {
    MagicArticleResponse createArticle(MagicArticleRequest article);

    MagicArticleResponse getArticleById(UUID id);

    List<MagicArticleResponse> getArticles(MagicArticleType type);

    MagicArticleResponse updateArticle(UUID id, MagicArticleRequest article);

    void deleteArticle(UUID id);
}
