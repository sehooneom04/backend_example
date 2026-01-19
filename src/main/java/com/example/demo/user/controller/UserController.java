package com.example.demo.user.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.user.dto.response.AddUserResponseDto;
import com.example.demo.user.dto.request.AddUserRequestDto;
import com.example.demo.user.dto.request.ChangeEmailRequestDto;
import com.example.demo.user.dto.response.ChangeEmailResponseDto;
import com.example.demo.user.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    @PostMapping("/add-user")
    public ResponseEntity<? super AddUserResponseDto> addUser (
        @RequestBody @Valid AddUserRequestDto requestBody
    ) {
        ResponseEntity<? super AddUserResponseDto> response = userService.addUser(requestBody);
        return response;
    }

    @PostMapping("/change-email")
    public ResponseEntity<? super ChangeEmailResponseDto> changeEmail (
        @RequestBody @Valid ChangeEmailRequestDto requestBody
    ) {
        ResponseEntity<? super ChangeEmailResponseDto> response = userService.changeEmail(requestBody);
        return response;
    }
    


}
