package com.sgic.mappertest.dto.responseDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentListResponseDTO {
    private String message;
    private List<StudentResponseDTO> students;
}
