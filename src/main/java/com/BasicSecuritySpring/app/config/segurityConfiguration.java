package com.BasicSecuritySpring.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.BasicSecuritySpring.app.jwt.JwtAuthenticationFilter;

import lombok.RequiredArgsConstructor;

@Configuration 
@EnableWebSecurity 
@RequiredArgsConstructor
public class segurityConfiguration {

    private final AuthenticationProvider authProvider;
    private final JwtAuthenticationFilter jwtAutenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{

    /*
        return http
            .csrf(csrf -> 
                csrf.disable())
            .authorizeHttpRequests(authorizeHttpRequest -> 
                                    authorizeHttpRequest.requestMatchers("/auth/**").permitAll().anyRequest().authenticated())
            .formLogin(Customizer.withDefaults())     
            .build();
    */

    /* 
            return http
            .csrf(csrf -> 
                csrf.disable())
            .authorizeHttpRequests(authorizeHttpRequest -> 
                                    authorizeHttpRequest.requestMatchers("/auth/**").hasRole("1"))
            .formLogin(Customizer.withDefaults())     
            .build();

    */
    return http
            .csrf(csrf -> 
                csrf.disable())
            .authorizeHttpRequests(authorizeHttpRequest -> 
                                    authorizeHttpRequest.requestMatchers("/auth/**")
                                    .permitAll()
                                    .anyRequest()
                                    .authenticated())
            .sessionManagement(sessionManager -> 
            sessionManager
            .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authenticationProvider(authProvider)
            .addFilterBefore(jwtAutenticationFilter, UsernamePasswordAuthenticationFilter.class)
            .build();
    }

}
