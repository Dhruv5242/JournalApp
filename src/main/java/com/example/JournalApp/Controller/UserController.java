package com.example.JournalApp.Controller;

import com.example.JournalApp.Repository.UserRepository;
import com.example.JournalApp.entity.User;
import com.example.JournalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    public List<User> getAllUsers(){
        return userService.getAll();
    }

    @PutMapping
    public void createUser(@RequestBody  User user){
        userService.saveEntry(user);
    }
}
