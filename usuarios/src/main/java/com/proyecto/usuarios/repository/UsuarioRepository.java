package com.proyecto.usuarios.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.usuarios.model.usuario;

public interface UsuarioRepository extends JpaRepository<usuario, Long> {
    
}
