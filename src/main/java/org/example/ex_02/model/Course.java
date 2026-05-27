package org.example.ex_02.model;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Course {

    private Long id;
    private String courseName;
    private String instructor;
    private Integer durationHours;
    private Double fee;
}
