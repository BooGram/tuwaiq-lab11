package com.example.tuwaiqlab11.Service;

import com.example.tuwaiqlab11.Api.ApiException;
import com.example.tuwaiqlab11.Model.Post;
import com.example.tuwaiqlab11.Repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    public List<Post> getPosts() {
        return postRepository.findAll();
    }

    public void addPost(Post post) {
        postRepository.save(post);
    }

    public void updatePost(Integer id, Post post) {
        Post oldPost = postRepository.getPostByPostId(id);

        if (oldPost == null) {
            throw new ApiException("Post not found");
        }
        oldPost.setTitle(post.getTitle());
        oldPost.setContent(post.getContent());
        oldPost.setPublishDate(post.getPublishDate());

        postRepository.save(oldPost);
    }

    public void deletePost(Integer id) {
        Post selectedPost = postRepository.getPostByPostId(id);

        if (selectedPost == null) {
            throw new ApiException("Post not found");
        }
        postRepository.delete(selectedPost);
    }
    public List<Post> getPostsByUserId(Integer id){
        return postRepository.findPostsByUserId(id);
    }
    public List<Post> getPostsByTitle(String title) {
        return postRepository.findPostsByTitle(title);
    }

    public List<Post> getPostsBeforeDate(LocalDate date) {
        return postRepository.findPostsByPublishDateBefore(date);
    }

    public List<Post> getPostsByCategoryId(Integer categoryId) {
        return postRepository.getPostsByCategoryId(categoryId);
    }
    public List<Post> getPostsByDateRange(LocalDate startDate, LocalDate endDate) {
        if (startDate.isAfter(endDate)) {
            throw new ApiException("Start date must be before end date");
        }
        return postRepository.getPostsByDateRange(startDate, endDate);
    }

}
