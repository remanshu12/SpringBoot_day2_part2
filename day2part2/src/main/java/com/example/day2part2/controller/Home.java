package com.example.day2part2.controller;

import ch.qos.logback.core.BasicStatusManager;
import com.example.day2part2.model.StudentModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class Home {
    @GetMapping("/")
    public StudentModel getStudent() {
        StudentModel student = new StudentModel(1,"remanshu","remanshugoyal1@gmail.com");
        return student;
    }
    @GetMapping("/userdata")
    public ArrayList<StudentModel> getUserData() {
        ArrayList<StudentModel> students = new ArrayList<>();
        students.add(new StudentModel(1,"hghf","jdfjd@mail.com"));
        students.add(new StudentModel(2,"hhjekdfs","jdfjdf@mail.com"));
        students.add(new StudentModel(3,"hghf","jdfjd@mail.com"));
        students.add(new StudentModel(4,"hghf","jdfjd@mail.com"));
        students.add(new StudentModel(5,"hghf","jdfjd@mail.com"));
        return students;
    }


}
