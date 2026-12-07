package com.bizFlow.common.modules.user.controller;

import com.bizFlow.common.modules.user.dto.UserResponse;
import com.bizFlow.common.modules.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users") //Base API URL එක
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping //HTTP GET request එකURL එකෙන් ID ලබාගැනීම
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) { //PathVariable - URL එකෙන් ID ලබාගැනීම
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
