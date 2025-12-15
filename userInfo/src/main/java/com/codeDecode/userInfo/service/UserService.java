package com.codeDecode.userInfo.service;

import com.codeDecode.userInfo.dto.UserDto;
import com.codeDecode.userInfo.entity.User;
import com.codeDecode.userInfo.mapper.UserMapper;
import com.codeDecode.userInfo.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService
{
    @Autowired
    UserRepo userRepo;

    public UserDto addUser(UserDto userDto) {

        User savingUser=UserMapper.userDtoToUser(userDto);

        User savedUser=userRepo.save(savingUser);
        UserDto samplDto=UserMapper.userToUserDto(savedUser);

        return samplDto;
    }

    public ResponseEntity<UserDto> fetchUserDetailsById(Integer userId) {
       Optional<User> foundUser = userRepo.findById(userId);
         if (foundUser.isPresent())
             return new ResponseEntity<>(UserMapper.userToUserDto(foundUser.get()), HttpStatus.OK);
         return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);

    }
}
