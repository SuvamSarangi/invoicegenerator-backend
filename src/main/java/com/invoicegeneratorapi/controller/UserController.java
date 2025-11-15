package com.invoicegeneratorapi.controller;

import com.invoicegeneratorapi.entity.User;
import com.invoicegeneratorapi.repository.UserRepository;
import com.invoicegeneratorapi.service.UserService;
import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    @Autowired
    private final UserService userService;
    @Autowired
    private final UserRepository userRepository;
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    private User createOrUpdateUser(@RequestBody User user, Authentication authentication){
        try{
            if (!authentication.getName().equals(user.getClerkId())){
                throw new ResponseStatusException(HttpStatus.FORBIDDEN,"User does not have permission to access this resource");
            }
            return userService.saveOrUpdateUser(user);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }



}
