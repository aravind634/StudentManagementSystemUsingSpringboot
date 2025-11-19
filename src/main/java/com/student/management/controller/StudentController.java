package com.student.management.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.management.Converter.StudentConverter;
import com.student.management.data_transfer_object.StudentDto;
import com.student.management.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping(value = "/api")
public class StudentController {
	
	private StudentService service;

	@GetMapping(value = "/getAll")
	public ResponseEntity<List<StudentDto>> getAllStudents()
	{
		List<StudentDto> students = service.getAllStudent();
	    return ResponseEntity.ok(students);
	}
	
	@PostMapping(value = "/create")
	public ResponseEntity<StudentDto> createStudent(@Valid @RequestBody StudentDto student) {
	    StudentDto savedStudent = service.createStudent(StudentConverter.dtoTostudent(student));
	    return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<StudentDto> updateStudent(
	        @PathVariable Long id,
	        @RequestBody StudentDto dto) {
	    
	    StudentDto updatedStudent = service.updateStudent(id, dto);
	    return ResponseEntity.ok(updatedStudent);
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<StudentDto> getStudent(@PathVariable Long id) {
	    StudentDto student = service.getStudent(id);
	    return ResponseEntity.ok(student);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
	    service.deleteStudent(id);
	    return ResponseEntity.noContent().build(); 
	}

}
