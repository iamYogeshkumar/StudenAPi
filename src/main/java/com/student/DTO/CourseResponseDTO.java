package com.student.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CourseResponseDTO {

	    private Long id;
	    private String courseName;
	    private String duration;
	    private Double fees;
	    private String instructorName;
}
