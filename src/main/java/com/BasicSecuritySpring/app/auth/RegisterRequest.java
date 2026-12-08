package com.BasicSecuritySpring.app.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@Builder 
@AllArgsConstructor 
@NoArgsConstructor 
public class RegisterRequest {

    private String cedula;
    private String contrasenia;
    private String nombre;
    private String apellido;
    private Integer rol;
}
