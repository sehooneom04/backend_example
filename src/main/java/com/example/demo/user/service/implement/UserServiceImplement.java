package com.example.demo.user.service.implement;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import com.example.demo.user.dto.request.AddUserRequestDto;
import com.example.demo.user.dto.response.AddUserResponseDto;
import com.example.demo.user.dto.request.ChangeEmailRequestDto;
import com.example.demo.user.dto.response.ChangeEmailResponseDto;

import com.example.demo.user.entity.UserEntity;
import com.example.demo.user.repository.UserRepository;
import com.example.demo.user.service.UserService;
import com.example.demo.global.dto.ResponseDto;

@Service
@RequiredArgsConstructor

public class UserServiceImplement implements UserService{
    private final UserRepository userRepository;

    @Override
    public ResponseEntity<? super AddUserResponseDto> addUser(AddUserRequestDto dto) {
        String name = dto.getName();
        UserEntity userEntity = userRepository.findByName(name);
        if(userEntity != null) {
            return ResponseDto.badRequest();
        }

        try {
            UserEntity newUser = new UserEntity();
            newUser.setName(dto.getName());
            newUser.setAge(dto.getAge());
            newUser.setEmail(dto.getEmail());
            userRepository.save(newUser);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseDto.databaseError();
        }
        
        return AddUserResponseDto.success();
    }

    @Override
    public ResponseEntity<? super ChangeEmailResponseDto> changeEmail(ChangeEmailRequestDto dto) {
        String name = dto.getName();
        UserEntity userEntity = userRepository.findByName(name);
        if(userEntity == null) {
            return ResponseDto.badRequest();
        }
        try {
            userEntity.setEmail(dto.getEmail());
            userRepository.save(userEntity);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseDto.databaseError();
        }
        return ChangeEmailResponseDto.success();
    }
}