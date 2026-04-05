package com.sgic.mappertest.service;

import com.sgic.mappertest.dto.requestDTO.StudentRequestDTO;
import com.sgic.mappertest.dto.responseDTO.MessageDTO;
import com.sgic.mappertest.dto.responseDTO.StudentResponseDTO;
import com.sgic.mappertest.dto.responseDTO.StudentResponseDataMessageDTO;
import com.sgic.mappertest.dto.responseDTO.StudentListResponseDTO;

import java.util.List;

public interface StudentService {
    StudentResponseDataMessageDTO addStudent(StudentRequestDTO studentRequestDTO);
    StudentListResponseDTO viewStudent();
    StudentResponseDataMessageDTO updateStudent(Long id, StudentRequestDTO studentRequestDTO);
    MessageDTO deleteStudent(Long id);
    StudentResponseDTO getStudentById(Long id);
    StudentListResponseDTO searchStudent(String keyword);
}
