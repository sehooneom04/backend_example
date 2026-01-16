package com.example.demo.user.dto.response;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.demo.global.dto.ResponseDto;

public class AddUserResponseDto extends ResponseDto {
    private AddUserResponseDto () {
        super(); 
    }

    public static ResponseEntity<AddUserResponseDto> success() {
        AddUserResponseDto responseBody = new AddUserResponseDto();
        return ResponseEntity.status(HttpStatus.OK).body(responseBody);
    }
}


