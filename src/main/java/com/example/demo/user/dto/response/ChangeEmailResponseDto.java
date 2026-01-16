package com.example.demo.user.dto.response;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.demo.global.dto.ResponseDto;

public class ChangeEmailResponseDto extends ResponseDto {
    private ChangeEmailResponseDto () {
        super(); 
    }

    public static ResponseEntity<ChangeEmailResponseDto> success() {
        ChangeEmailResponseDto responseBody = new ChangeEmailResponseDto();
        return ResponseEntity.status(HttpStatus.OK).body(responseBody);
    }
}
