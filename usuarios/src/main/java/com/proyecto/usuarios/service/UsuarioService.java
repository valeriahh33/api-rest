package com.proyecto.usuarios.service;

import com.proyecto.usuarios.dto.UsuarioResponseDTO;
import com.proyecto.usuarios.model.usuario;
import com.proyecto.usuarios.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public UsuarioResponseDTO crearUsuario(usuario usuario) {

        repository.save(usuario);

        return new UsuarioResponseDTO(
                usuario.getNombre().toUpperCase(),
                usuario.getApellido().toUpperCase()
        );
    }

    public List<usuario> listarUsuarios() {
        return repository.findAll();
    }

    public Optional<usuario> obtenerPorId(Long id) {
        return repository.findById(id);
    }
}

