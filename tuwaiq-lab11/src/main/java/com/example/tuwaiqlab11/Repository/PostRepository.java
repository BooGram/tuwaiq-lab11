package com.example.tuwaiqlab11.Repository;

import com.example.tuwaiqlab11.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Integer> {
    Post getPostByPostId(Integer postId);

    List<Post> findPostsByTitle(String title);

    List<Post> findPostsByPublishDateBefore(LocalDate date);


    @Query("select p from Post p where p.categoryId=?1")
    List<Post> getPostsByCategoryId(Integer categoryId);

    @Query("select p from Post p where p.userId=?1")
    List<Post> findPostsByUserId(Integer id);

    @Query("select p from Post p where p.publishDate between ?1 and ?2")
    List<Post> getPostsByDateRange(LocalDate startDate, LocalDate endDate);

}
