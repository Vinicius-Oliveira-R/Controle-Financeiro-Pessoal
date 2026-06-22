package com.financeiro.backend.service;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financeiro.backend.model.UsuarioModel;
import com.financeiro.backend.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;
    public UsuarioModel cadastrarUsuario(UsuarioModel usuario) {
        Optional<UsuarioModel> usuarioExistente = usuarioRepository.findByEmail(usuario.getEmail());
        if (usuarioExistente.isPresent()) {
            throw new IllegalArgumentException("Email já cadastrado");
        }
        return usuarioRepository.save(usuario);
    }
    public UsuarioModel login(String email, String senha) {
        Optional<UsuarioModel> usuarioOpt = usuarioRepository.findByEmail(email);
        if(usuarioOpt.isEmpty()){
            throw  new RuntimeException("Usuário não encontrado");
        }
        UsuarioModel usuario = usuarioOpt.get();
        
        if(!usuario.get().getSenha().equals(senha)){
            throw new RuntimeException("Senha incorreta");
        }
        return usuario;
    }
}