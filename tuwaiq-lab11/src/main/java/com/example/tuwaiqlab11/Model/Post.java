package com.example.tuwaiqlab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer postId;
    @Column(nullable = false)
    @NotNull(message = "CategoryID cannot be null")
    private Integer categoryId;
    @Column(nullable = false)
    @NotEmpty(message = "Title cannot be null")
    private String title;
    @Column(nullable = false)
    @NotEmpty(message = "content cannot be null")
    private String content;
    @Column(nullable = false)
    @NotNull(message = "userID cannot be null")
    private Integer userId;
    @Column(nullable = false)
    @NotNull(message = "Publish date cannot be null")
    private LocalDate publishDate;

}