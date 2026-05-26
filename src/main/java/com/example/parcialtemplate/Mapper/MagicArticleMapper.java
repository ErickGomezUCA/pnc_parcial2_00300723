package com.example.parcialtemplate.Mapper;

import com.example.parcialtemplate.DTO.Response.MagicArticleResponse;
import com.example.parcialtemplate.Model.MagicArticle;
import org.springframework.stereotype.Component;

@Component
public class MagicArticleMapper {
    public MagicArticleResponse toResponse(MagicArticle article) {
        return MagicArticleResponse.builder()
                .id(article.getId())
                .name(article.getName())
                .type(article.getType())
                .price(article.getPrice())
                .provider(article.getProvider())
                .build();
    }
}
