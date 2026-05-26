package com.example.parcialtemplate.Controller;

import com.example.parcialtemplate.DTO.Request.MagicArticleRequest;
import com.example.parcialtemplate.DTO.Response.MagicArticleResponse;
import com.example.parcialtemplate.Model.Enum.MagicArticleType;
import com.example.parcialtemplate.Service.MagicArticleService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/artefacts")
@AllArgsConstructor
public class MagicArticleController {
    private final MagicArticleService magicArticleService;

    @PostMapping("/")
    ResponseEntity<MagicArticleResponse> createArticle(@Valid @RequestBody MagicArticleRequest article) {
        return ResponseEntity.status(HttpStatus.CREATED).body(magicArticleService.createArticle(article));
    }

    @GetMapping("/")
    ResponseEntity<List<MagicArticleResponse>> getArticles(@RequestParam(name = "category") MagicArticleType type) {
        return ResponseEntity.status(HttpStatus.OK).body(magicArticleService.getArticles(type));
    }

    @GetMapping("/{id}")
    ResponseEntity<MagicArticleResponse> getArticleById(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(magicArticleService.getArticleById(id));
    }

    @PutMapping("/{id}")
    ResponseEntity<MagicArticleResponse> updateArticle(@PathVariable UUID id, @Valid @RequestBody MagicArticleRequest article) {
        return ResponseEntity.status(HttpStatus.OK).body(magicArticleService.updateArticle(id, article));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteArticle(@PathVariable UUID id) {
        magicArticleService.deleteArticle(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
