package ru.netology.nosql.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.netology.nosql.error.ErrorDelete;
import ru.netology.nosql.model.User;
import ru.netology.nosql.repository.UserRepository;

import java.util.List;

@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public User getUser(String id) {
        return userRepository.findById(id).orElse(null);
    }

    public User addUser(User user) {
        return userRepository.save(user);
    }

    public User updateUser(User user) {
        return userRepository.save(user);
    }

    public void deleteUser(String id) {
        if (userRepository.findById(id).isEmpty()) {
            throw new ErrorDelete("Пользователь с id: " + id + " не найден");
        }
        userRepository.deleteById(id);
    }
}
