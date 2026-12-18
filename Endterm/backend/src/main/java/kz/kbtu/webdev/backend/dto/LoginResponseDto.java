package kz.kbtu.webdev.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class LoginResponseDto {
    private String token;
    private String fullName;
}
