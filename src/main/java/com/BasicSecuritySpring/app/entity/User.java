package com.BasicSecuritySpring.app.entity;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@Builder 
@AllArgsConstructor
@NoArgsConstructor 
@Entity 
@Table(name = "USUARIOS", uniqueConstraints = {@UniqueConstraint (columnNames = {"cedula"})})
public class User implements UserDetails{

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_usuario;

    @Column(name="cedula", nullable = false)
    private String cedula;

    @Column(name="contrasenia")
    private String contrasenia;

    @Column(name="nombre")
    private String nombre;

    @Column(name="apellido")
    private String apellido;

    @Column(name="rol")
    private Integer rol;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(rol+""));
    }
    @Override
    public String getPassword() {
        return contrasenia;
    }
    @Override
    public String getUsername() {
        return cedula;
    }


}
