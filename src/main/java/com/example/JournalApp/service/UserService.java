package com.example.JournalApp.service;

import com.example.JournalApp.Repository.UserRepository;
import com.example.JournalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class UserService {
    @Autowired
    private UserRepository userRepository;

        public void saveEntry(User user){
            userRepository.save(user);
        }

        public List<User> getAll(){
            return userRepository.findAll();
        }

        public Optional<User> findById(ObjectId id){
            return userRepository.findById(id);
        }

        public void deleteById(ObjectId id){
            userRepository.deleteById(id);
        }
}
