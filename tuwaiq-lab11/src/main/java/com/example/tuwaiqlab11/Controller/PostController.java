package com.example.tuwaiqlab11.Controller;

import com.example.tuwaiqlab11.Api.ApiException;
import com.example.tuwaiqlab11.Api.ApiResponse;
import com.example.tuwaiqlab11.Model.Post;
import com.example.tuwaiqlab11.Service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/post")
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllPosts() {
        return ResponseEntity.status(200).body(postService.getPosts());
    }
    @PostMapping("/add")
    public ResponseEntity<?> addPost(@RequestBody @Valid Post post, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        postService.addPost(post);
        return ResponseEntity.status(200).body(new ApiResponse("Post added successfully"));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Integer id, @RequestBody @Valid Post post, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        try {
            postService.updatePost(id, post);
            return ResponseEntity.status(200).body(new ApiResponse("Post updated successfully"));
        } catch (ApiException e) {
            return ResponseEntity.status(400).body(new ApiResponse(e.getMessage()));
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Integer id) {
        try {
            postService.deletePost(id);
            return ResponseEntity.status(200).body(new ApiResponse("Post deleted successfully"));
        } catch (ApiException e) {
            return ResponseEntity.status(400).body(new ApiResponse(e.getMessage()));
        }
    }
    @GetMapping("UserPosts/{id}")
    public ResponseEntity<?> getPostsByUserId(@PathVariable Integer id){
        return ResponseEntity.status(200).body(postService.getPostsByUserId(id));
    }
    @GetMapping("/by-title/{title}")
    public ResponseEntity<?> getPostsByTitle(@PathVariable String title) {
        return ResponseEntity.status(200).body(postService.getPostsByTitle(title));
    }

    @GetMapping("/before-date/{date}")
    public ResponseEntity<?> getPostsBeforeDate(@PathVariable LocalDate date) {
        return ResponseEntity.status(200).body(postService.getPostsBeforeDate(date));
    }

    @GetMapping("/by-category/{categoryId}")
    public ResponseEntity<?> getPostsByCategoryId(@PathVariable Integer categoryId) {
        return ResponseEntity.status(200).body(postService.getPostsByCategoryId(categoryId));
    }
    @GetMapping("/by-date-range/{startDate}/{endDate}")
    public ResponseEntity<?> getPostsByDateRange(@PathVariable LocalDate startDate, @PathVariable LocalDate endDate) {
        try {
            return ResponseEntity.status(200).body(postService.getPostsByDateRange(startDate, endDate));
        } catch (ApiException e) {
            return ResponseEntity.status(400).body(new ApiResponse(e.getMessage()));
        }
    }



}
