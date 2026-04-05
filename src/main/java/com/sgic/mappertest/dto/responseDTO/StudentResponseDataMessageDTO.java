package com.sgic.mappertest.dto.responseDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentResponseDataMessageDTO {
    private String message;
    private StudentResponseDTO data;
}
