package com.example.ex4.dto.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProgressResponse {

    private Integer totalLessonsCompleted;

    private List<String> completedCourses;
}