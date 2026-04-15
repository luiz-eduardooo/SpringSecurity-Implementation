package com.projeto.security.controllers;

import com.projeto.security.DTOS.UserCadastroDTO;
import com.projeto.security.DTOS.UserResponseDTO;
import com.projeto.security.entities.User;
import com.projeto.security.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/usuarios")
public class UserController {
    @Autowired
    UserService service;

    @PostMapping("/cadastrar")
    public ResponseEntity<UserResponseDTO> userRegister(@RequestBody UserCadastroDTO dto){
        return ResponseEntity.ok().body(service.RegisterUser(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<Optional<UserResponseDTO>> userLogin(@RequestBody UserCadastroDTO dto){
        return ResponseEntity.ok().body(service.loginUser(dto));
    }
}
