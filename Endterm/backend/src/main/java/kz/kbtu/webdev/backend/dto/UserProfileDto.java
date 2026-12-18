package kz.kbtu.webdev.backend.dto;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class UserProfileDto {
    private String login;
    private String fullName;
    private LocalDate birthDate;
//    private int age;
    private boolean isAdmin;
}
