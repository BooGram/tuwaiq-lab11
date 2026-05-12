package com.example.tuwaiqlab11.Controller;

import com.example.tuwaiqlab11.Api.ApiException;
import com.example.tuwaiqlab11.Api.ApiResponse;
import com.example.tuwaiqlab11.Model.Comment;
import com.example.tuwaiqlab11.Service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/comment")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllComments() {
        return ResponseEntity.status(200).body(commentService.getComments());
    }
    @PostMapping("/add")
    public ResponseEntity<?> addComment(@RequestBody @Valid Comment comment, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        commentService.addComment(comment);
        return ResponseEntity.status(200).body(new ApiResponse("Comment added successfully"));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateComment(@PathVariable Integer id, @RequestBody @Valid Comment comment, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        try {
            commentService.updateComment(id, comment);
            return ResponseEntity.status(200).body(new ApiResponse("Comment updated successfully"));
        } catch (ApiException e) {
            return ResponseEntity.status(400).body(new ApiResponse(e.getMessage()));
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteComment(@PathVariable Integer id) {
        try {
            commentService.deleteComment(id);
            return ResponseEntity.status(200).body(new ApiResponse("Comment deleted successfully"));
        } catch (ApiException e) {
            return ResponseEntity.status(400).body(new ApiResponse(e.getMessage()));
        }
    }
    @GetMapping("/by-post/{postId}")
    public ResponseEntity<?> getCommentsByPostId(@PathVariable Integer postId) {
        return ResponseEntity.status(200).body(commentService.getCommentsByPostId(postId));
    }
    @GetMapping("/by-user/{userId}")
    public ResponseEntity<?> getCommentsByUserId(@PathVariable Integer userId) {
        return ResponseEntity.status(200).body(commentService.getCommentsByUserId(userId));
    }



}
