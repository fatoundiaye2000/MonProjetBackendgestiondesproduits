package com.example.demo.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.dto.UserDTO;
import com.example.demo.entities.User;
import com.example.demo.repos.UserRepository;
import com.example.demo.service.UserService;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private ModelMapper modelMapper;
    
    @Autowired
    private UserRepository userRepository;

    @Override
    public User convertDtoToEntity(UserDTO userDTO) {
        return modelMapper.map(userDTO, User.class);
    }

    @Override
    public UserDTO convertEntityToDto(User user) {
        return modelMapper.map(user, UserDTO.class);
    }

    @Override
    public UserDTO findById(Long id) {
        return convertEntityToDto(userRepository.getReferenceById(id));
    }

    @Override
    public List<UserDTO> findAll() {
        return userRepository.findAll().stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO save(UserDTO userDTO) {
        return convertEntityToDto(userRepository.save(convertDtoToEntity(userDTO)));
    }

    @Override
    public UserDTO update(UserDTO userDTO) {
        return convertEntityToDto(userRepository.save(convertDtoToEntity(userDTO)));
    }

    @Override
    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }
}
