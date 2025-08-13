package com.example.interfaces;

import com.example.application.UserService;
import com.example.domain.aggregates.UserAggregate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public UserAggregate getUser(@PathVariable("id") String userId) {
        return userService.getUserById(userId);
    }

    @PostMapping
    public UserAggregate createUser(@RequestParam String name, @RequestParam String email) {
        return userService.createUser(name, email);
    }

    @PutMapping("/{id}/name")
    public void updateUserName(@PathVariable("id") String userId, @RequestParam String name) {
        userService.updateUserName(userId, name);
    }

    @PutMapping("/{id}/email")
    public void updateUserEmail(@PathVariable("id") String userId, @RequestParam String email) {
        userService.updateUserEmail(userId, email);
    }
}