package com.example.GSB.controller;

import com.example.GSB.model.User;
import com.example.GSB.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/visiteurs")
    public ResponseEntity<List<User>> getAllVisiteurs() {
        return ResponseEntity.ok(userService.getAllUsers());
    }
}
