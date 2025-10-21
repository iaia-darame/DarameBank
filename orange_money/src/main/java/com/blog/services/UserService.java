package com.blog.services;

import com.blog.dtos.UserDTO;
import com.blog.entities.User;
import com.blog.repositories.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /*
    * Listagem de users
    */
    public Page<User> allUsers(Pageable pageable){
        return userRepository.findAll(pageable);
    }

    /*
    * Listagem de users
    */
    public Optional<User> findUserById(Long id){
        return Optional.ofNullable(userRepository.findById(id).orElseThrow(() -> new RuntimeException("User " + id + " was not found!")));
    }

    /*
    * Para cadastro de usuario
    */
    public User registerUser(UserDTO userDTO){

        if(userRepository.findUserByNumberPiece(userDTO.getNumber_piece())){
            new RuntimeException("This document already exist");
        }

        User user = new User();

        BeanUtils.copyProperties(userDTO, user);
        user.setStatus(true);

        return userRepository.save(user);
    }

    /*
    * Para cadastro de usuario
    */
    public User updateUser(Long id, UserDTO userDTO){
        return userRepository.findById(id)
                .map(user -> {
                    user.setFirstname(userDTO.getFirstname());
                    user.setLastname(userDTO.getLastname());
                    user.setBirth(userDTO.getBirth());
                    user.setNumber_piece(userDTO.getNumber_piece());
                    user.setStatus(userDTO.isStatus());

                    return userRepository.save(user);
                })
                .orElseThrow(() -> new RuntimeException("User " + id + " was not found!"));
    }

    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }


}
