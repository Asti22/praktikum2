package com.example.demo.service;

import com.example.demo.model.dto.UserAddRequest;
import com.example.demo.model.dto.UserDto;

import java.util.List;

public interface UserService {
    UserDto Adduser(UserAddRequest request);
    List<UserDto> geAllUser();
    UserDto getUserById(String id);
    UserDto updateUser(String id,UserAddRequest request);
    void DeleteUser(String id);
}
