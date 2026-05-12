package com.example.tuwaiqlab11.Service;

import com.example.tuwaiqlab11.Api.ApiException;
import com.example.tuwaiqlab11.Model.User;
import com.example.tuwaiqlab11.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public void addUser(User user) {
        userRepository.save(user);
    }

    public void updateUser(Integer id, User user) {
        User oldUser = userRepository.getUserByUserId(id);

        if (oldUser == null) {
            throw new ApiException("User not found");
        }
        oldUser.setUsername(user.getUsername());
        oldUser.setEmail(user.getEmail());
        oldUser.setPassword(user.getPassword());
        oldUser.setRegistrationDate(user.getRegistrationDate());

        userRepository.save(oldUser);
    }

    public void deleteUser(Integer id) {
        User selectedUser = userRepository.getUserByUserId(id);

        if (selectedUser == null) {
            throw new ApiException("User not found");
        }
        userRepository.delete(selectedUser);
    }
    public List<User> getUsersRegisteredAfter(LocalDate date) {
        return userRepository.getUsersRegisteredAfter(date);
    }

}