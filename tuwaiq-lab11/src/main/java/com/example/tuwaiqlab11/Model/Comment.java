package com.example.tuwaiqlab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer commentId;
    @Column(nullable = false)
    @NotNull(message = "userID cannot be null")
    private Integer userId;
    @Column(nullable = false)
    @NotNull(message = "postID cannot be null")
    private Integer postId;
    @Column(nullable = false)
    @NotEmpty(message = "content cannot be null")
    private String content;
    @Column(nullable = false)
    @NotNull(message = "Comment date cannot be null")
    private LocalDate commentDate;
}

