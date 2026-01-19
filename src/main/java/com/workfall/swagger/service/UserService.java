package com.workfall.swagger.service;


import com.workfall.swagger.dto.UserRequest;
import com.workfall.swagger.dto.UserResponse;
import com.workfall.swagger.entity.User;
import com.workfall.swagger.repository.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepo userRepo;


    public UserResponse create(UserRequest userRequest){
        User user = User.builder()
                .name(userRequest.getName())
                .email(userRequest.getEmail())
                .password(userRequest.getPassword())
                .age(userRequest.getAge())
                .build();

        User saved = userRepo.save(user);

        return UserResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .email(saved.getEmail())
                .age(saved.getAge())
                .build();
    }

    public UserResponse getUser(Long id){
        User user = userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .age(user.getAge())
                .build();

    }
}
