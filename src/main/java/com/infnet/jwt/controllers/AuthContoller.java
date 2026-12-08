package com.infnet.jwt.controllers;

import com.infnet.jwt.dtos.UsuarioRequest;
import com.infnet.jwt.entities.UserEntitiy;
import com.infnet.jwt.repositories.UserRepository;
import com.infnet.jwt.services.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthContoller {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private AuthenticationManager authenticationManage;
    private JwtService jwtService;

    public AuthContoller(JwtService jwtService, AuthenticationManager authenticationManage, UserRepository repository, PasswordEncoder passwordEncoder){
        this.userRepository = repository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManage = authenticationManage;
        this.jwtService = jwtService;
    }


    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrar(@RequestBody UsuarioRequest req){
        if(this.userRepository.findByUsername(req.getUsername()).isPresent()){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("erro","Usuário já existe"));
        }

        UserEntitiy user = new UserEntitiy(null, req.getUsername(), passwordEncoder.encode(req.getPassword()));

        UserEntitiy novo = this.userRepository.save(user);

        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id", novo.getId(), "username", novo.getUsername()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UsuarioRequest req){
        try {

            authenticationManage.authenticate(new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));

            return  ResponseEntity.ok(Map.of("token", jwtService.gerarToken(req.getUsername())));


        } catch (AuthenticationException e) {
           return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("erro", "Usuário e/ou senha invalidos"));
        }
    }


}
