package kz.kbtu.webdev.backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SaveStudentDto {
    private String nickName;
    private String fullName;
    private double gpa;
}
