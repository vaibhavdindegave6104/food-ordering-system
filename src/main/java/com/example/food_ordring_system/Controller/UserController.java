package com.example.food_ordring_system.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.food_ordring_system.Entity.User;
import com.example.food_ordring_system.Service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    UserService service;

    // Get all users
    @GetMapping
    public List<User> getAllUser() {
        return service.getAllUsers();
    }

    // Get user by ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable int id) {
        return service.getUserById(id);
    }

    // Register user
    @PostMapping
    public User saveUser(@RequestBody User user) {
        return service.saveUser(user);
    }

    // Update user
    @PutMapping
    public User updateUser(@RequestBody User user) {
        return service.updatUser(user);
    }

    // Delete user
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {
        return service.deleteUser(id);
    }

    // Login using GET
    @GetMapping("/login/{email}/{password}")
    public User loginGet(@PathVariable String email,
                         @PathVariable String password) {
        return service.login(email, password);
    }


    // Login using POST
    @PostMapping("/login")
    public User login(@RequestBody User user) {
        return service.login(user.getEmail(), user.getPassword());
    }
}