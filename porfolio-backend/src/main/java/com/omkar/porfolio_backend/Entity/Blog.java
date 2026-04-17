package com.omkar.porfolio_backend.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDateTime;



@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Blog {
    @Column(nullable = false)
    private String title;
    @Column(columnDefinition = "Text")
    private String content;
    @Column(nullable = false)
    private Category category;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime createdAt;
    private LocalDateTime publishedAt;
    private String author;
    @Enumerated(EnumType.STRING)
    private BlogStatus status = BlogStatus.DRAFT;
    long viewCount=0;

}
