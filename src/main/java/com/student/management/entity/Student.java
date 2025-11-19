package com.student.management.entity;

import io.micrometer.common.lang.NonNull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "student")
@Entity
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "student_id")
	@NonNull
	@NotEmpty(message  = "id must not be not empty")
	@Size(max = 100,min = 1)
	private Long id;

	@Column(name = "student_rollNo")
	@NonNull
	@NotEmpty
	private String rollNo;
	
	@Column(name = "student_firstName")
	@NonNull
	@NotEmpty
	@Size(min = 1,max = 20)
	private String firstName;
	
	@Column(name = "student_latName")
	@NonNull
	@NotEmpty
	@Size(min = 1,max = 20,message = "fisrtName and lastName should be separated with space")
	private String lastName;
	
	@Column(name = "student_email")
	@NonNull
	@NotEmpty
	@Size(min = 1,max = 30)
	private String email;
	
	@Column(name = "student_email")
	@NonNull
	@NotEmpty
	@Size(min = 10,max = 10,message = "The PhoneNumber must be 10 letter")
	private String phoneNumber;
}
