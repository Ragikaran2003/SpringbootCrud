package com.sgic.mappertest.mapper;
import com.sgic.mappertest.dto.requestDTO.StudentRequestDTO;

import com.sgic.mappertest.dto.responseDTO.StudentResponseDTO;
import com.sgic.mappertest.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface StudentMapper {
    Student toEntity(StudentRequestDTO studentRequestDTO);
    StudentResponseDTO toDTO(Student student);
    void updateEntity(@MappingTarget Student student, StudentRequestDTO studentRequestDTO);
}
