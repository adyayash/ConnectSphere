package com.connectsphere.userservice.dto;

import lombok.Data;

@Data
public class UserDto {
    private Long id;
    private String name, email;
}
