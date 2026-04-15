package com.projeto.security.service;

import com.projeto.security.DTOS.UserCadastroDTO;
import com.projeto.security.DTOS.UserResponseDTO;
import com.projeto.security.entities.User;
import com.projeto.security.repositories.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class UserService {

    @Autowired
    private UserRepository repository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserResponseDTO RegisterUser(UserCadastroDTO dados){
        User user = new User();
        BeanUtils.copyProperties(dados, user);
        Optional<User> userExists = repository.findByEmailOrCpf(user.getEmail(), user.getCpf());
        if(userExists.isPresent()){
            throw new RuntimeException("Error: Email ou CPF ja cadastrados!");
        }
        String passwordEncode = passwordEncoder.encode(user.getPassword());
        user.setPassword(passwordEncode);
       repository.save(user);
       return new UserResponseDTO(user.getEmail(), user.getCpf(), user.getName());
    }

    public Optional<UserResponseDTO> loginUser(UserCadastroDTO dados){
        Optional<User> user = repository.findByEmailOrCpf(dados.email(), dados.cpf());
        if(user.isEmpty()){
            throw new RuntimeException("ERRO: EMAIL OU SENHA INVÁLIDOS!");
        }
        return user.map(usuario-> {
            if (passwordEncoder.matches(dados.password(),usuario.getPassword())){
                return new UserResponseDTO(usuario.getEmail(), usuario.getCpf(), usuario.getName());
            }
            throw new RuntimeException("Error: Email ou senha invalidos!");
        });
    }
}
