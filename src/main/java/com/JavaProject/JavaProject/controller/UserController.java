package com.JavaProject.JavaProject.controller;

import com.JavaProject.JavaProject.model.User;
import com.JavaProject.JavaProject.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

        @Autowired
        UserService userService;

        @GetMapping("/get/{id}")
        public User getUserById(@PathVariable Long id){
            return userService.getUserById(id);
        }

        @GetMapping("/getAll")
        public List<User> getAllUsers(){
            return userService.getAllUsers();
        }

        @PostMapping("/create")
        public void createUser(@RequestBody User user) {
            userService.createUser(user);
        }

        @PutMapping("/update")
        public void updateUser(@RequestBody User user) {
            userService.updateUser(user);
        }

        @DeleteMapping("/delete/{id}")
        public void deleteUser(@PathVariable Long id){
            userService.deleteUser(id);
        }
}


