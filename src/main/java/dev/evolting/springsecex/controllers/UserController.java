package dev.evolting.springsecex.controllers;

import dev.evolting.springsecex.models.User;
import dev.evolting.springsecex.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody  User user) {
        return userService.saveUser(user);
    }
}
