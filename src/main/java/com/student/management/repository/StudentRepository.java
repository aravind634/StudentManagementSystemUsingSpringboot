package com.student.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.student.management.entity.Student;


@Repository
//No need to again mention @Repository because Jpa respository already have @repository inbuilt
public interface StudentRepository extends JpaRepository<Student, Long>{

}
