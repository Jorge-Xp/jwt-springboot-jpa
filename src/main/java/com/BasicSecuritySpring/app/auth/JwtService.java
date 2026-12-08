package com.BasicSecuritySpring.app.auth;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;



/**
 * JwtService
 */
@Service 
public class JwtService {

    @Value("${security.jwt.secret-key}")
    private String secretKey;
    
    public String getToken(UserDetails user) {
        return getToken(new HashMap<>(),user);
    }

    private String getToken(Map<String,Object> extraClaims, UserDetails user) {
        long now = System.currentTimeMillis();

        return Jwts.builder()
        .claims(extraClaims)
        .subject(user.getUsername())
        .issuedAt(new Date(now))
        .expiration(new Date(now + 1000*60*24))
        .signWith(getKey(), Jwts.SIG.HS256)
        .compact();
    }

    private SecretKey getKey(){
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    // --- 2. NUEVOS MÉTODOS DE EXTRACCIÓN Y VALIDACIÓN (Nuevas versiones JJWT 0.12+) ---

    // Extrae el username del token
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // Valida si el token le pertenece al usuario y no ha expirado
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    // Comprueba si la fecha de expiración del token ya pasó
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    // Extrae la fecha de expiración
    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    // Método genérico útil para extraer cualquier Claim individual
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    // Lee y parsea todos los Claims del token usando la sintaxis moderna Jwts.parser()
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getKey()) // En JJWT 0.12+ se usa verifyWith en lugar de setSigningKey
                .build()
                .parseSignedClaims(token) // En JJWT 0.12+ se usa parseSignedClaims en lugar de parseClaimsJws
                .getPayload(); // En JJWT 0.12+ se usa getPayload() en lugar de getBody()
    }
}
