package com.sgic.mappertest.controller;

import com.sgic.mappertest.dto.requestDTO.StudentRequestDTO;
import com.sgic.mappertest.dto.responseDTO.MessageDTO;
import com.sgic.mappertest.dto.responseDTO.StudentResponseDTO;
import com.sgic.mappertest.dto.responseDTO.StudentResponseDataMessageDTO;
import com.sgic.mappertest.dto.responseDTO.StudentListResponseDTO;
import com.sgic.mappertest.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentResponseDataMessageDTO createStudent(@RequestBody StudentRequestDTO studentRequestDTO) {
        return studentService.addStudent(studentRequestDTO);
    }

    @GetMapping
    public StudentListResponseDTO getAllStudent() {
        return studentService.viewStudent();
    }

    @PutMapping("/{id}")
    public StudentResponseDataMessageDTO updateStudent(@PathVariable Long id, @RequestBody StudentRequestDTO studentRequestDTO) {
        return studentService.updateStudent(id, studentRequestDTO);
    }

    @DeleteMapping("/{id}")
    public MessageDTO deleteStudent(@PathVariable Long id) {
        return studentService.deleteStudent(id);
    }

    @GetMapping("/{id}")
    public StudentResponseDTO studentGetById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @GetMapping("/search")
    public StudentListResponseDTO searchStudent(@RequestParam String keyword) {
        return studentService.searchStudent(keyword);
    }
}
