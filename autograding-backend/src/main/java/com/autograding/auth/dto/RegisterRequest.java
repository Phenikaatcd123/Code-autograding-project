package com.autograding.auth.dto;

import com.autograding.common.constants.Role;
import lombok.Data;

@Data
public class RegisterRequest {
    private String fullName;
    private String email;
    private String password;
    private Role role;
}
