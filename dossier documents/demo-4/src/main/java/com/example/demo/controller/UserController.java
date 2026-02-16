package com.example.demo.controller;

import com.example.demo.dto.UserDTO;
import com.example.demo.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {
    
    @Autowired
    private UserServiceImpl userService;

    @GetMapping("/all")
    public List<UserDTO> getAllUsers() {
        return userService.findAll();
    }

    @GetMapping("/getById/{id}")
    public UserDTO getUserById(@PathVariable Long id) {
        return userService.findById(id);
    }

    @PostMapping("/save")
    public void createUser(@RequestBody UserDTO userDTO) {
        userService.save(userDTO);
    }

    @PutMapping("/update")
    public void updateUser(@RequestBody UserDTO userDTO) {
        userService.update(userDTO);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteById(id);
    }
}
