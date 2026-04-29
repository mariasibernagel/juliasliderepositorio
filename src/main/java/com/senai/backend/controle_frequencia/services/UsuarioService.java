package com.senai.backend.controle_frequencia.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.backend.controle_frequencia.models.Usuario;
import com.senai.backend.controle_frequencia.repositories.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;
    
    public Long contarUsuarios() {
        return usuarioRepository.count();
    }

    public Usuario buscarUsuario(Integer id) {
        return usuarioRepository.findById(id).get();
    }

    public List <Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }
}
