package com.proyecto.usuarios.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.usuarios.dto.UsuarioResponseDTO;
import com.proyecto.usuarios.model.usuario;
import com.proyecto.usuarios.service.UsuarioService;

@RestController
@RequestMapping("/api")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    // 1️⃣ Crear usuario (con auth)
    @PostMapping("/usuarios")
    public UsuarioResponseDTO crear(@RequestBody usuario usuario) {
        return service.crearUsuario(usuario);
    }

    // 2️⃣ Listar usuarios (sin auth)
    @GetMapping("/usuarios")
    public List<usuario> listar() {
        return service.listarUsuarios();
    }

    // 3️⃣ Obtener por id (con auth)
    @GetMapping("/usuarios/{id}")
    public usuario obtener(@PathVariable Long id) {
        return service.obtenerPorId(id).orElseThrow();
    }

    // 4️⃣ Endpoint con parámetros
    @GetMapping("/params")
    public Object params(
            @RequestParam String nombre,
            @RequestParam String apellido
    ) {
        return new Object() {
            public String nombreCompleto = nombre + " " + apellido;
        };
    }
}

