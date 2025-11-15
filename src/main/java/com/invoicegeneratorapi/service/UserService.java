package com.invoicegeneratorapi.service;


import com.invoicegeneratorapi.entity.User;
import com.invoicegeneratorapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    @Autowired
    private final UserRepository userRepository;


    public User saveOrUpdateUser(User user){
       Optional<User> optionalUser =  userRepository.findByClerkId(user.getClerkId());
       if (optionalUser.isPresent()){
            User existingUser = optionalUser.get();
            existingUser.setEmail(user.getEmail());
            existingUser.setFirstName(user.getFirstName());
            existingUser.setLastName(user.getLastName());
            existingUser.setPhotoUrl(user.getPhotoUrl());
            existingUser = userRepository.save(existingUser);
            return existingUser;
       }

      return userRepository.save(user);
    }

    public void deleteAccount(String clerkId){
      User existingUser = userRepository.findByClerkId(clerkId)
                .orElseThrow(()-> new RuntimeException("user not found"));

      userRepository.delete(existingUser);
    }

    public User getAccountByClerkId(String clerkId){
       return userRepository.findByClerkId(clerkId)
                .orElseThrow(()-> new RuntimeException("user not found"));
    }
}
