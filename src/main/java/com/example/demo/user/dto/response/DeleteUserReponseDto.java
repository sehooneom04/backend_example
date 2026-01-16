package com.example.demo.user.dto.response;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.demo.global.dto.ResponseDto;

public class DeleteUserReponseDto extends ResponseDto {
    private DeleteUserReponseDto () {
        super(); 
    }

    public static ResponseEntity<DeleteUserReponseDto> success() {
        DeleteUserReponseDto responseBody = new DeleteUserReponseDto();
        return ResponseEntity.status(HttpStatus.OK).body(responseBody);
    }
}


