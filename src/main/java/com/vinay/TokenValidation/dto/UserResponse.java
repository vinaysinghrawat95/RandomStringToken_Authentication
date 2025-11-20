package com.vinay.TokenValidation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class UserResponse {

    private long id;
    private String emailId;
    private boolean active;


}
