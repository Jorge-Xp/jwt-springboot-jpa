package com.BasicSecuritySpring.app.auth;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.UserDetails;

import com.BasicSecuritySpring.app.entity.User;
import com.BasicSecuritySpring.app.repository.UserRepository;

import lombok.RequiredArgsConstructor;

/**
 * AuthService
 */
@Service 
@RequiredArgsConstructor 
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(),request.getPassword()));
        UserDetails user = userRepository.findByCedula(request.getUsername()).orElseThrow();
        String token = jwtService.getToken(user);
        return AuthResponse.builder()
        .token(token)
        .build();
    }

    public AuthResponse register(RegisterRequest request) {
        
        User user = User.builder()
            .cedula(request.getCedula())
            .contrasenia(passwordEncoder.encode(request.getContrasenia()))
            .nombre(request.getNombre())
            .apellido(request.getApellido())
            .rol(request.getRol())
            .build();

            userRepository.save(user);

            return AuthResponse.builder()
                .token(jwtService.getToken(user))
                .build();

    }

}
