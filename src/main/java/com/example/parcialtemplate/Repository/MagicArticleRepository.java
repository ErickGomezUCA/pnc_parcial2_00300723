package com.example.parcialtemplate.Repository;

import com.example.parcialtemplate.Model.Enum.MagicArticleType;
import com.example.parcialtemplate.Model.MagicArticle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MagicArticleRepository extends JpaRepository<MagicArticle, UUID> {
    Optional<MagicArticle> findByName(String name);

    // Queries
    List<MagicArticle> findAllByType(MagicArticleType type);
}
