package com.example.demo.service;

import java.util.List;
import com.example.demo.dto.UserDTO;
import com.example.demo.entities.User;

public interface UserService {
    UserDTO findById(Long id);
    List<UserDTO> findAll();
    UserDTO save(UserDTO userDTO);
    UserDTO update(UserDTO userDTO);
    void deleteById(Long id);
    User convertDtoToEntity(UserDTO userDTO);
    UserDTO convertEntityToDto(User user);
}
