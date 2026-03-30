package dev.codeio.HelloWorld.service;

import dev.codeio.HelloWorld.models.User;
import dev.codeio.HelloWorld.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public User getTodoById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found"));

    }
}
