package com.example.demo.user.service;

import org.springframework.http.ResponseEntity;

import com.example.demo.user.dto.response.AddUserResponseDto;
import com.example.demo.user.dto.request.AddUserRequestDto;
import com.example.demo.user.dto.response.ChangeEmailResponseDto;
import com.example.demo.user.dto.request.ChangeEmailRequestDto;


public interface UserService {
        ResponseEntity<? super AddUserResponseDto> addUser(AddUserRequestDto dto);
        ResponseEntity<? super ChangeEmailResponseDto> changeEmail(ChangeEmailRequestDto dto);
}
