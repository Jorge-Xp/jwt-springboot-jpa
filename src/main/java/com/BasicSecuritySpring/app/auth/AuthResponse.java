package com.BasicSecuritySpring.app.auth;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data 
@Builder 
@AllArgsConstructor 
@NoArgsConstructor 
public class AuthResponse {

    private String token;
}
