package com.example.backend.services;

import com.example.backend.dtos.UserDTO;

public interface UsersService {
    UserDTO createUser(UserDTO userDTO);
    UserDTO getUserById(Long id);
    UserDTO updateUser(Long id, UserDTO userDTO);
    void deleteUser(Long id);
}
