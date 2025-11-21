package com.vinay.TokenValidation.service;

import com.vinay.TokenValidation.dto.LoginRequest;
import com.vinay.TokenValidation.dto.SignUpRequest;
import com.vinay.TokenValidation.dto.UserResponse;
import com.vinay.TokenValidation.model.Users;
import com.vinay.TokenValidation.repostiory.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepo repo;

    public String saveUser(SignUpRequest signUpRequest) {
        Users user = new Users();
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        if(signUpRequest.getEmailId().matches(emailRegex)){
            user.setEmailId(signUpRequest.getEmailId());
        }else{
            throw new RuntimeException("Please enter valid email");
        }

        user.setPassword(signUpRequest.getPassword());

        //Generate random string
        String token = Long.toHexString(Double.doubleToLongBits(Math.random()));
        user.setToken(token);

        System.out.println(user.getEmailId());
        System.out.println(user.getPassword());
        System.out.println(user.getToken());

        repo.save(user);
        return "Your token is : "+ token;

    }

    public UserResponse tokenAuthentication(String token) {
        UserResponse response = new UserResponse();
        Users user = repo.findByToken(token);
        if(user == null){
            System.out.println("User not found");
            throw new NullPointerException("User not found");
        }
        user.setActive(true);
        user.setToken(null);
        repo.save(user);
        response.setId(user.getId());
        response.setEmailId(user.getEmailId());
        response.setActive(user.isActive());

        
        return response;
    }

    public String userLogin(LoginRequest loginRequest) {
        Users user = repo.findByEmailId(loginRequest.getEmailId());

        if(user != null && user.getPassword().equals(loginRequest.getPassword()) && user.isActive()) {
            return "Login successfully";
        }
        return "Login failed";
    }
}
