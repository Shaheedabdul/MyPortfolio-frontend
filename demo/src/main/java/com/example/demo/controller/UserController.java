package com.example.demo.controller;

import com.example.demo.model.domain.User;
import com.example.demo.model.services.UserManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping("/link")
public class UserController {
    @Autowired
   private UserManager userManager;

    @PostMapping("save")
    public User createUser(@RequestBody User user){
        return userManager.saveUser(user);
    }
}
