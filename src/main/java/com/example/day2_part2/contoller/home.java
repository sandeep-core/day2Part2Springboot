package com.example.day2_part2.contoller;

import com.example.day2_part2.model.Student_model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class home {
    @GetMapping("/")
    public ArrayList<Student_model> getStudent(){
        ArrayList<Student_model> list = new ArrayList<>();

        list.add(new Student_model(1, "Sandeep","sandeep.singh@gmail.com"));
        list.add(new Student_model(2, "kuldeep","kuldeep.singh@gmail.com"));
        list.add(new Student_model(3, "pradeep","pradeep.singh@gmail.com"));
        list.add(new Student_model(4, "navdeep","navdeep.singh@gmail.com"));
        list.add(new Student_model(5, "mandeep","mandeep.singh@gmail.com"));
                return list;
    }
}
