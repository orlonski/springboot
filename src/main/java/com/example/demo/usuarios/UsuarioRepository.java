package com.example.demo;

import com.example.demo.usuarios.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Spring cria automaticamente os métodos: save, findAll, findById, delete, etc
}