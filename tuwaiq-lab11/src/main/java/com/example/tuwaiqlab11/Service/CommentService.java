package com.example.tuwaiqlab11.Service;

import com.example.tuwaiqlab11.Api.ApiException;
import com.example.tuwaiqlab11.Model.Comment;
import com.example.tuwaiqlab11.Repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {


    private final CommentRepository commentRepository;

    public List<Comment> getComments() {
        return commentRepository.findAll();
    }

    public void addComment(Comment comment) {
        commentRepository.save(comment);
    }

    public void updateComment(Integer id, Comment comment) {
        Comment oldComment = commentRepository.getCommentByCommentId(id);

        if (oldComment == null) {
            throw new ApiException("Comment not found");
        }
        oldComment.setContent(comment.getContent());
        oldComment.setCommentDate(comment.getCommentDate());


        commentRepository.save(oldComment);
    }

    public void deleteComment(Integer id) {
        Comment selectedComment = commentRepository.getCommentByCommentId(id);

        if (selectedComment == null) {
            throw new ApiException("Comment not found");
        }
        commentRepository.delete(selectedComment);
    }
    public List<Comment> getCommentsByPostId(Integer postId) {
        return commentRepository.getCommentsByPostId(postId);
    }
    public List<Comment> getCommentsByUserId(Integer userId) {
        return commentRepository.findCommentsByUserId(userId);
    }

}
