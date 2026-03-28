package com.paypal.user_service.Controller;


import com.paypal.user_service.Entity.Users;
import com.paypal.user_service.Services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @PostMapping
    public ResponseEntity<Users> createUser(@RequestBody Users users){
        Users users1 = userService.createUser(users);
        return ResponseEntity.status(HttpStatus.CREATED).body(users1);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Users> getUserById(@PathVariable Long id) {
        Users users = userService.getUserById(id);
        return new ResponseEntity<>(users,HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Users>> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }




}
