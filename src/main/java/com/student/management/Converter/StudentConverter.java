package com.student.management.Converter;

import com.student.management.data_transfer_object.StudentDto;
import com.student.management.entity.Student;

public class StudentConverter {

	
	public static StudentDto studentToDto(Student student)
	{
		StudentDto dto = new StudentDto(
				student.getId(),student.getRollNo(),student.getFirstName(),student.getLastName(),student.getEmail(), student.getPhoneNumber());
		return dto;
				
	}
	
	public static Student dtoTostudent(StudentDto studentDto)
	{
		Student student= new Student(
				studentDto.getId(),studentDto.getRollNo(),studentDto.getFirstName(),studentDto.getLastName(),studentDto.getEmail(), studentDto.getPhoneNumber());
		return student;
		
	}
}
