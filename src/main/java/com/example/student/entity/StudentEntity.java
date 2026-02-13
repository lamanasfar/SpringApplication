package com.example.student.entity;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class StudentEntity {
    private Integer id;
    private String name;
    private String email;
    private Integer age;
}
