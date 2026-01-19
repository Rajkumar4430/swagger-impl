package com.workfall.swagger.controller;

import com.workfall.swagger.dto.UserRequest;
import com.workfall.swagger.dto.UserResponse;
import com.workfall.swagger.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class UserController {
    private final UserService userService;


    @Operation(
            summary = "Create new User",
            description = "Validates and stores user in the database",
            responses = {
                    @ApiResponse(responseCode = "200", description = "User created successfully"),
                    @ApiResponse(responseCode = "400", description = "Validation failed")
            }
    )
    @PostMapping("/users")
    public ResponseEntity<UserResponse> create(@RequestBody @Valid UserRequest request){
        return ResponseEntity.ok(userService.create(request));
    }


    @Operation(
            summary = "Fetch user by ID",
            description = "Returns a user from the database"
    )
    @GetMapping("/Users/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUser(id));
    }
}
