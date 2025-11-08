package com.example.demo.controller;

import com.example.demo.entity.Student;
import com.example.demo.enums.Major;
import com.example.demo.reponsitory.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/new")
    public String showNewStudentForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("majors", Major.values());
        model.addAttribute("pageTitle", "Thêm sinh viên mới");
        model.addAttribute("content", "add-student :: content");
        return "layout";
    }

    @PostMapping("/save")
    public String saveStudent(
            @Valid @ModelAttribute("student") Student student,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            System.out.println("Có lỗi validation!");
            model.addAttribute("majors", Major.values());
            model.addAttribute("pageTitle", "Thêm sinh viên mới");
            model.addAttribute("content", "add-student :: content");
            return "layout";
        }

        studentRepository.save(student);
        return "redirect:/students";
    }

    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", studentRepository.findAll());
        model.addAttribute("pageTitle", "Danh sách sinh viên");
        model.addAttribute("content", "list-students :: content");
        return "list-students";
    }
}