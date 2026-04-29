package com.senai.backend.controle_frequencia.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.senai.backend.controle_frequencia.models.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer>{
    
}
