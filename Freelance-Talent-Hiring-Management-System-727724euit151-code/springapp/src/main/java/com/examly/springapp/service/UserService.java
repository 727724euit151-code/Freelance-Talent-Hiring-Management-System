package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    UserRepository repo;
    public User addUser(User user){
        repo.save(user);
        return user;
    }
    public List<User> getAllUsers(){
        return repo.findAll();
    }
    public User getUserById(Long userId){
        return repo.findById(userId).orElse(null);
    }
    public User updateUser(User user){
        return repo.save(user);
        
    }
}
