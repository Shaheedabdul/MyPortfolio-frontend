package com.example.demo.model.services;

import com.example.demo.model.dao.UserRepository;
import com.example.demo.model.domain.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserManager {
    @Autowired
    private UserRepository userRepository;

    public com.example.demo.model.domain.User saveUser(User user){
        return userRepository.save(user);
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }
}
