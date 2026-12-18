package kz.kbtu.webdev.backend.dto;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class ViewCourseDto {
    private Long courseId;
    private String courseCode;
    private String courseName;
    private String description;
    private int credits;
}
