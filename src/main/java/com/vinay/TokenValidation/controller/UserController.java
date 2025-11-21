package com.vinay.TokenValidation.controller;

import com.vinay.TokenValidation.dto.LoginRequest;
import com.vinay.TokenValidation.dto.SignUpRequest;
import com.vinay.TokenValidation.dto.UserResponse;
import com.vinay.TokenValidation.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class UserController {

    private final UserService service;
    @GetMapping("/home")
    public String greet(){
        return "Hello vinay!";
    }

    @PostMapping("/signUp")
    public ResponseEntity<String> saveUser(@RequestBody SignUpRequest signUpRequest){
        return new ResponseEntity<>(service.saveUser(signUpRequest), HttpStatus.CREATED);
    }

    @GetMapping("/authenticate/{token}")
    public ResponseEntity<UserResponse> tokenAuthentication(@PathVariable String token){
        return new ResponseEntity<>(service.tokenAuthentication(token), HttpStatus.ACCEPTED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> userLogin(@RequestBody LoginRequest loginRequest){
        return new ResponseEntity<>(service.userLogin(loginRequest), HttpStatus.OK);
    }
}
