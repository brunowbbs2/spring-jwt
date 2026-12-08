package com.infnet.jwt.services;

import com.infnet.jwt.entities.UserEntitiy;
import com.infnet.jwt.repositories.UserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService implements UserDetailsService {

    private UserRepository repository;

    public UserService(UserRepository repository){
        this.repository = repository;
    }

    //loadUserByUserName
    @Override
    public UserDetails loadUserByUsername(String username){

        Optional<UserEntitiy> usuario = this.repository.findByUsername(username);

        if(usuario.isEmpty()){
            throw  new UsernameNotFoundException("Usuário não encontrado") ;
        }

        return User.withUsername(usuario.get().getUsername()).password(usuario.get().getPassword()).build();

    }

}
