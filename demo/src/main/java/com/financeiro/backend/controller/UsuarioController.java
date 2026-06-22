package com.financeiro.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.financeiro.backend.model.UsuarioModel;
import com.financeiro.backend.service.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "http://localhost:3000")
public class UsuarioController{
    @Autowired
    private UsuarioService usuarioService;
    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrarUsuario(@RequestBody UsuarioModel usuarioModel){
        try{
            UsuarioModel novoUsuario = usuarioService.cadastrarUsuario(usuarioModel);
            return ResponseEntity.ok(novoUsuario);  
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UsuarioModel dadosLogin){
        try {
            UsuarioModel usuarioAutenticado = usuarioService.login(dadosLogin.getEmail(),dadosLogin.getSenha());
            return  ResponseEntity.ok(HttpStatus.OK).body(usuarioAutenticado);  
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }   
}