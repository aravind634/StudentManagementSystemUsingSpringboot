package com.student.management.service.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.student.management.Converter.StudentConverter;
import com.student.management.data_transfer_object.StudentDto;
import com.student.management.entity.Student;
import com.student.management.repository.StudentRepository;
import com.student.management.service.StudentService;


@Service
public class StudentImpl implements StudentService{
	
//	@Autowired
	private StudentRepository studentRepository;
	
	public StudentImpl(StudentRepository studentRepository) {
		super();
		this.studentRepository = studentRepository;
	}

	@Override
	public List<StudentDto> getAllStudent() {
		
		List<Student> students = studentRepository.findAll();
		
		List<StudentDto> studentDto = students.stream().map(StudentConverter::studentToDto).toList();
		
		return studentDto;
	}

	@Override
	public StudentDto createStudent(Student student) {
	    Student savedStudent = studentRepository.save(student);
	    return StudentConverter.studentToDto(savedStudent);
	}

	@Override
	
	public StudentDto updateStudent(Long id, StudentDto dto) {
	    Student student = studentRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Student not found"));

	    if (dto.getFirstName() != null) {
	        student.setFirstName(dto.getFirstName());
	    }
	    if (dto.getLastName() != null) {
	        student.setLastName(dto.getLastName());
	    }
	    if (dto.getEmail() != null) {
	        student.setEmail(dto.getEmail());
	    }
	    if (dto.getPhoneNumber() != null) {
	        student.setPhoneNumber(dto.getPhoneNumber());
	    }
	    if (dto.getRollNo() != null) {
	        student.setRollNo(dto.getRollNo());
	    }

	    return StudentConverter.studentToDto(studentRepository.save(student));
	}

	@Override
	public StudentDto getStudent(Long id) {
		Student student = studentRepository.findById(id).orElseThrow(()->new RuntimeException("student not found in the database"));
		return StudentConverter.studentToDto(student);
	}

	@Override
	public void deleteStudent(Long id) {
		studentRepository.deleteById(id);
	}

}
