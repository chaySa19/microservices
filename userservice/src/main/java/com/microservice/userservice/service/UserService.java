package com.microservice.userservice.service;

import com.microservice.userservice.dto.RegisterRequest;
import com.microservice.userservice.dto.UserResponse;
import com.microservice.userservice.model.User;
import com.microservice.userservice.repository.UserRepository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    
    @Autowired
    private UserRepository repository;
    public UserResponse register(RegisterRequest request) {

        if(repository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email already exist");
        }
        User user= new User();
        user.setPassword(request.getPassword());
        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());

        User userSaved= repository.save(user);
        UserResponse userResponse= new UserResponse();
        userResponse.setId(userSaved.getId());
        userResponse.setLastName(userSaved.getLastName());
        userResponse.setFirstName(userSaved.getFirstName());
        userResponse.setEmail(userSaved.getEmail());
        userResponse.setPassword(userSaved.getPassword());
        userResponse.setCreatedAt(userSaved.getCreatedAt());
        userResponse.setUpdatedAt(userSaved.getUpdatedAt());
        return userResponse;


    }

    public UserResponse getUserProfile(String userId) {

        User user= repository.findById(userId)
                .orElseThrow(()->new RuntimeException("User Not Found"));

        UserResponse userResponse = new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setLastName(user.getLastName());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setEmail(user.getEmail());
        userResponse.setPassword(user.getPassword());
        userResponse.setCreatedAt(user.getCreatedAt());
        userResponse.setUpdatedAt(user.getUpdatedAt());

        return userResponse;

    }
}
