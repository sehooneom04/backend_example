package com.example.demo.user.dto.request;

import lombok.Getter;  //@+g
import lombok.NoArgsConstructor;  //@+g
import lombok.Setter;  //@+g

@Getter
@Setter
@NoArgsConstructor
public class ChangeEmailRequestDto {
    private String name;
    private String email;
}
