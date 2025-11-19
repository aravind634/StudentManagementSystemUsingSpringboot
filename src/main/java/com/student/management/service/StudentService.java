package com.student.management.service;

import java.util.List;

import com.student.management.data_transfer_object.StudentDto;
import com.student.management.entity.Student;

public interface StudentService {

	List<StudentDto> getAllStudent();
	
	StudentDto createStudent(Student student);
	
	StudentDto updateStudent(Long id,StudentDto dto);
	
	StudentDto getStudent(Long id);
	
	void deleteStudent(Long id);
	
	
}
