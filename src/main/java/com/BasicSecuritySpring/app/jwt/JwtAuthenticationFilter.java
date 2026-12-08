package com.BasicSecuritySpring.app.jwt;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import com.BasicSecuritySpring.app.auth.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component 
@RequiredArgsConstructor 
public class JwtAuthenticationFilter extends OncePerRequestFilter{

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) 
            throws ServletException, IOException {
            
        String token = getTokenFromRequest(request);

        // Si no hay token, simplemente dejamos pasar la petición al siguiente filtro
        if (token == null) {
            filterChain.doFilter(request, response);
            return;
        }

        // Si hay token, procesamos la autenticación
        String username = jwtService.extractUsername(token);

        // Validamos si hay usuario y si no está ya autenticado en este hilo/request
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);

            // Validamos si el token no ha expirado y pertenece al usuario
            if (jwtService.isTokenValid(token, userDetails)) {
                
                // Creamos el objeto de autenticación con los roles/permisos del usuario
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails, 
                        null, 
                        userDetails.getAuthorities()
                );
                
                // Adjuntamos detalles adicionales de la petición HTTP (como la IP) al token de autenticación
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                
                // ¡EL PASO CLAVE!: Guardamos la autenticación en el contexto de Spring Security
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // CONTINUAR LA CADENA: Crucial para que la petición llegue a tu @RestController
        filterChain.doFilter(request, response);
    }


    private String getTokenFromRequest(HttpServletRequest request){

        final String authHeader = request.getHeader(org.springframework.http.HttpHeaders.AUTHORIZATION); // NO CONFUNDIR CON HttpHeaders de java.net
        
        if(StringUtils.hasText(authHeader) && authHeader.startsWith("Bearer ")){
            return authHeader.substring(7);
        }
        
        return null;
    }

}
