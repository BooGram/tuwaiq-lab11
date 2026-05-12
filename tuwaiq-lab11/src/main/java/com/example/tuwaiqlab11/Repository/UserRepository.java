package com.example.tuwaiqlab11.Repository;

import com.example.tuwaiqlab11.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    User getUserByUserId(Integer userId);

    @Query("select u from User u where u.registrationDate > ?1")
    List<User> getUsersRegisteredAfter(LocalDate date);
}
