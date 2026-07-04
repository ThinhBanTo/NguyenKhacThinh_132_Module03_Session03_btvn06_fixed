package com.example.coursemanagementsystem.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@Data
@Setter
@Getter
@ToString
public class Instructor {
    private Integer id;
    private String name;
    private String email;

    //tạo mqh: giáo viên lưu list Courses của mình (ví mới tạo nó sẽ null cần tạo 1 danh sách mới)
    private List<Course> Courses =new ArrayList<>();

}
