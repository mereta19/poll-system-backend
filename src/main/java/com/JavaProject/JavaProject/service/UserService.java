package com.JavaProject.JavaProject.service;

import com.JavaProject.JavaProject.model.User;

import java.util.List;

public interface UserService {
    public User getUserById(Long id);
    public List<User> getAllUsers();
    public void createUser(User user) ;
    public void updateUser(User user);
    public void deleteUser(Long id);
}

