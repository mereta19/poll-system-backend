package com.JavaProject.JavaProject.service;

import com.JavaProject.JavaProject.model.User;
import com.JavaProject.JavaProject.repository.UserAnswerRepository;
import com.JavaProject.JavaProject.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    UserAnswerRepository userAnswerRepository;

    @Override
    public User getUserById(Long id) {
        return userRepository.getUserById(id);
    }
    public List<User> getAllUsers(){
        return userRepository.getAllUsers();
    }

    @Override
    public void createUser(User user)  {
        userRepository.createUser(user);
    }

    @Override
    public void updateUser(User user) {
        userRepository.updateUser(user);
    }

    @Override
    public void deleteUser(Long id) {
        userAnswerRepository.deleteAllUserAnswersByUserId(id);
        userRepository.deleteUser(id);
    }
}

