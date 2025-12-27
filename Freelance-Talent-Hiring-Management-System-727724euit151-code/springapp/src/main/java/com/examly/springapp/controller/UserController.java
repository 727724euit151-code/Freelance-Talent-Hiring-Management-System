package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping
public class UserController {
   @Autowired
   UserService service;
   @PostMapping("/api/users")
   public ResponseEntity<User> addUser(@RequestBody User user){
    try {
        User u=service.addUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(u);
    } catch (Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }

    }
    @GetMapping("/api/users")
    public List<User> getAllUsers(){
        return service.getAllUsers();
    }
    @GetMapping("/api/users/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable Long userId){
        User us=service.getUserById(userId);
        try {
            return ResponseEntity.status(HttpStatus.OK).body(us);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @PutMapping("/api/users/{userId}")
    public ResponseEntity<User> updateUser(@PathVariable Long userId,@RequestBody User user){
        try {
            user.setUserId(userId);
            User u=service.updateUser(user);
            return ResponseEntity.status(HttpStatus.OK).body(u);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
