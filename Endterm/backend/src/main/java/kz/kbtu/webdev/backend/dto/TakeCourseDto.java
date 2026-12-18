package kz.kbtu.webdev.backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TakeCourseDto {
    private Long groupId;
    private Long courseId;
}
