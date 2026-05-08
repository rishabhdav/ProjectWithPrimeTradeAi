package com.example.Project20.DTO;

import com.example.Project20.entity.UserRole;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponseDto {
    private String accessToken;
    private String tokenType;
    private String username;
    private String email;
    private UserRole role;
    private String fullName;
    private Integer age;
    private String gender;
    private String phoneNumber;
    private String address;
}
