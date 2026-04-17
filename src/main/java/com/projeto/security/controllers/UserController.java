package com.projeto.security.controllers;

import com.projeto.security.DTOS.TokenResponseDTO;
import com.projeto.security.DTOS.UserCadastroDTO;
import com.projeto.security.DTOS.UserLoginDTO;
import com.projeto.security.DTOS.UserResponseDTO;
import com.projeto.security.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/usuarios")
public class UserController {
    @Autowired
    UserService service;

    @PostMapping("/cadastrar")
    public ResponseEntity<UserResponseDTO> userRegister(@RequestBody @Valid UserCadastroDTO dto){
        return ResponseEntity.ok().body(service.RegisterUser(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponseDTO> userLogin(@RequestBody @Valid UserLoginDTO dto){
        return ResponseEntity.ok().body(service.loginUser(dto));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable UUID id){
        service.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasRole('USER')")
    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> putUser(@PathVariable UUID id, @RequestBody @Valid UserCadastroDTO dados){
        return ResponseEntity.ok().body(service.putUser(id, dados));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin/users")
    public ResponseEntity<List<UserResponseDTO>> getUsers(){
        return ResponseEntity.status(200).body(service.listUsers());
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/perfil")
    public ResponseEntity<UserResponseDTO> getProfile(){
        return ResponseEntity.status(200).body(service.lookUser());
    }
}
