package com.connectsphere.userservice.dto;

import lombok.Data;

@Data
public class LoginRequestDto {
    private String email, password;
}
