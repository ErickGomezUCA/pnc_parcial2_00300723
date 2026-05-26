package com.example.parcialtemplate.Model;

import com.example.parcialtemplate.Model.Enum.MagicArticleType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "magic_providers")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MagicProvider {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column
    @Enumerated(EnumType.STRING)
    private MagicArticleType type;

    @OneToMany(mappedBy = "provider")
    private List<MagicArticle> articles = new ArrayList<>();
}
