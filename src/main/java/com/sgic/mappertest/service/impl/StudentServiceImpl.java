package com.sgic.mappertest.service.impl;

import com.sgic.mappertest.dto.requestDTO.StudentRequestDTO;
import com.sgic.mappertest.dto.responseDTO.MessageDTO;
import com.sgic.mappertest.dto.responseDTO.StudentResponseDataMessageDTO;
import com.sgic.mappertest.dto.responseDTO.StudentListResponseDTO;
import com.sgic.mappertest.dto.responseDTO.StudentResponseDTO;
import com.sgic.mappertest.entity.Student;
import com.sgic.mappertest.exceptionHandler.ResourceNotFoundException;
import com.sgic.mappertest.mapper.StudentMapper;
import com.sgic.mappertest.repository.StudentRepository;
import com.sgic.mappertest.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentMapper studentMapper;
    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentMapper studentMapper, StudentRepository studentRepository) {
        this.studentMapper = studentMapper;
        this.studentRepository = studentRepository;
    }

    @Override
    public StudentResponseDataMessageDTO addStudent(StudentRequestDTO studentRequestDTO) {
        if (studentRepository.existsByEmail(studentRequestDTO.getEmail())) {
            throw new ResourceNotFoundException("Email already exists " + studentRequestDTO.getEmail());
        }
        Student student = studentMapper.toEntity(studentRequestDTO);
        Student isSaved = studentRepository.save(student);
        StudentResponseDTO studentResponseDTO = studentMapper.toDTO(isSaved);
        return new StudentResponseDataMessageDTO("Student Created Successfully !",studentResponseDTO);
    }

    @Override
    public StudentListResponseDTO viewStudent() {
        List<Student> students = studentRepository.findAll();
        List<StudentResponseDTO> studentResponseDTOS = new ArrayList<>();

        for (Student student : students) {
            StudentResponseDTO studentResponseDTO = studentMapper.toDTO(student);
            studentResponseDTOS.add(studentResponseDTO);
        }
        return new StudentListResponseDTO("All students retrieved successfully",studentResponseDTOS);
    }

    @Override
    public StudentResponseDataMessageDTO updateStudent(Long id, StudentRequestDTO studentRequestDTO) {
        Student existingStudent = studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student id not found"));

        studentMapper.updateEntity(existingStudent,studentRequestDTO);

//        if (studentRequestDTO.getFirstName() != null) {
//            existingStudent.setFirstName(studentRequestDTO.getFirstName());
//        }
//
//        if (studentRequestDTO.getLastName() != null) {
//            existingStudent.setLastName(studentRequestDTO.getLastName());
//        }
//
//        if (studentRequestDTO.getEmail() != null) {
//            existingStudent.setEmail(studentRequestDTO.getEmail());
//        }
//
//        if (studentRequestDTO.getPassword() != null) {
//            existingStudent.setPassword(studentRequestDTO.getPassword());
//        }
        Student isUpdated = studentRepository.save(existingStudent);

        StudentResponseDTO studentResponseDTO = studentMapper.toDTO(isUpdated);

        return new StudentResponseDataMessageDTO("Student Updated Successfully !", studentResponseDTO);
    }

    @Override
    public MessageDTO deleteStudent(Long id) {
        Student existStudent = studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User Not Found !"));

        studentRepository.delete(existStudent);

        return new MessageDTO("Student Deleted Success " + id);
    }

    @Override
    public StudentResponseDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User Not Found !"));
        return studentMapper.toDTO(student);
    }

    @Override
    public StudentListResponseDTO searchStudent(String keyword) {
        List<Student> students = studentRepository.findByFirstNameContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword,keyword);
        List<StudentResponseDTO> studentResponseDTOS = new ArrayList<>();

        for (Student student : students) {
            studentResponseDTOS.add(studentMapper.toDTO(student));
        }
        return new StudentListResponseDTO("Founded the Students !", studentResponseDTOS);
    }
}
