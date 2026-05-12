package com.example.tuwaiqlab11.Repository;

import com.example.tuwaiqlab11.Model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment,Integer> {
    Comment getCommentByCommentId(Integer commentId);

    List<Comment> findCommentsByUserId(Integer userId);

    @Query("select c from Comment c where c.postId=?1")
    List<Comment> getCommentsByPostId(Integer postId);

}
