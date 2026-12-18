package kz.kbtu.webdev.backend.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
public class CreateUserDto {
    private String login;
    private String password;
    private String confirmPassword;
    private String fullName;
    private LocalDate birthDate;
}
