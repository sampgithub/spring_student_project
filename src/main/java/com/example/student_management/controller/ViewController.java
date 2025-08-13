package com.example.student_management.controller;

import com.example.student_management.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/view-students")
    public String viewStudents(Model model) {
        model.addAttribute("students", studentRepository.findAll());
        return "students";
    }
}
