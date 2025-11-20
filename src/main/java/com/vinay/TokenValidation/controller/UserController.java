package com.vinay.TokenValidation.controller;

import com.vinay.TokenValidation.dto.LoginRequest;
import com.vinay.TokenValidation.dto.SignUpRequest;
import com.vinay.TokenValidation.dto.UserResponse;
import com.vinay.TokenValidation.service.UserService;
import lombok.AllArgsConstructor;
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
    public String saveUser(@RequestBody SignUpRequest signUpRequest){
        return service.saveUser(signUpRequest);
    }

    @GetMapping("/authenticate/{tokenId}")
    public UserResponse tokenAuthentication(@PathVariable String tokenId){
        return service.tokenAuthentication(tokenId);
    }

    @PostMapping("/login")
    public String userLogin(@RequestBody LoginRequest loginRequest){
        return service.userLogin(loginRequest);
    }
}
