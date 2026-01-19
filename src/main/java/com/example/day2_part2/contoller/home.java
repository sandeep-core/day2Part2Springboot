package com.example.day2_part2.contoller;

import com.example.day2_part2.model.Student_model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class home {
    @GetMapping("/")
    public Student_model getStudent(){
        Student_model student = new Student_model(1, "Sandeep","sandeep.singh@gmail.com");
                return student;
    }
}
