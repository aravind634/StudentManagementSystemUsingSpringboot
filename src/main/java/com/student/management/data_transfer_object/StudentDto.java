package com.student.management.data_transfer_object;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {
	
	private Long id;
	private String rollNo;
	
	private String firstName;
	
	private String lastName;

	private String email;
	
	private String phoneNumber;
}
