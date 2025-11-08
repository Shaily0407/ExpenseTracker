/*package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // GET all users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // CREATE new user
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

   @PostMapping("/login")
public String loginUser(@RequestBody User loginRequest) {
    System.out.println("Login Request: " + loginRequest.getEmail() + ", " + loginRequest.getPassword());
    User user = userService.findByEmail(loginRequest.getEmail());
    if (user != null && user.getPassword().equals(loginRequest.getPassword())) {
        return "Login successful!";
    } else {
        return "Invalid email or password";
    }
}

}*/package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // GET all users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // CREATE new user
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    // LOGIN endpoint
    @PostMapping("/login")
    public String loginUser(@RequestBody User loginRequest) {
        System.out.println("Login Request: " + loginRequest.getEmail() + ", " + loginRequest.getPassword());

        // find user by email
        User user = userService.findByEmail(loginRequest.getEmail());

        if (user != null && user.getPassword().equals(loginRequest.getPassword())) {
            return "Login successful!";
        } else {
            return "Invalid email or password";
        }
    }
}



