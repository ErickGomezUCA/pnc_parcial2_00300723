package com.example.parcialtemplate.Model;

import com.example.parcialtemplate.Model.Enum.MagicArticleType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "magic_articles")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MagicArticle {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column
    @Enumerated(EnumType.STRING)
    private MagicArticleType type;

    @Column
    private float price;

    @ManyToOne
    @JoinColumn(name = "magic_provider_id")
    private MagicProvider provider;
}
