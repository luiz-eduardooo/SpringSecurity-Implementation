package com.projeto.security.service;

import com.projeto.security.DTOS.TokenResponseDTO;
import com.projeto.security.DTOS.UserCadastroDTO;
import com.projeto.security.DTOS.UserLoginDTO;
import com.projeto.security.DTOS.UserResponseDTO;
import com.projeto.security.entities.User;
import com.projeto.security.exception.UserAlreadyExistsException;
import com.projeto.security.exception.UserDistinctException;
import com.projeto.security.exception.UsuarioNaoEncontradoException;
import com.projeto.security.repositories.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private TokenService tokenService;
    @Autowired
    private AuthenticationManager authenticationManager;

    public UserResponseDTO RegisterUser(UserCadastroDTO dados){
        User user = new User();
        BeanUtils.copyProperties(dados, user);
        Optional<User> userExists = repository.findByEmailOrCpf(user.getEmail(), user.getCpf());
        if(userExists.isPresent()){
            throw new UserAlreadyExistsException("Error: Email ou CPF ja cadastrados!");
        }
        String passwordEncode = passwordEncoder.encode(user.getPassword());
        user.setPassword(passwordEncode);
       repository.save(user);
       return new UserResponseDTO(user.getEmail(), user.getCpf(), user.getName());
    }

    public TokenResponseDTO loginUser(UserLoginDTO dados){
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(dados.email(), dados.password());
        User user = (User) authenticationManager.authenticate(authentication).getPrincipal();

        return new TokenResponseDTO(tokenService.gerarToken(user));
    }

    public UserResponseDTO putUser(UUID id, UserCadastroDTO dados){
        User userLogado = (User) Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getPrincipal();

        if(!userLogado.getId().equals(id)){
            throw new UserDistinctException("Tente Acessar o seu perfil próprio!");
        }
        BeanUtils.copyProperties(dados, userLogado);
        String passwordEncode = passwordEncoder.encode(userLogado.getPassword());
        userLogado.setPassword(passwordEncode);
        repository.save(userLogado);
        return new UserResponseDTO(userLogado.getEmail(), userLogado.getCpf(), userLogado.getName());
    }

    public void deleteUser(UUID id){
        User user = repository.findById(id).orElseThrow(()-> new UsuarioNaoEncontradoException("Usuário não encontrado!"));
        repository.delete(user);
    }

    public List<UserResponseDTO> listUsers(){
        return repository.findAll().stream().map((usuario)-> new UserResponseDTO(usuario.getEmail(), usuario.getCpf(), usuario.getName()))
                .collect(Collectors.toList());
    }

    public UserResponseDTO lookUser(){
        User userLogado = (User) Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getPrincipal();
        return new UserResponseDTO(userLogado.getEmail(), userLogado.getCpf(), userLogado.getName());
    }
}
