package com.studentmanagementsystem.repository;

import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.studentmanagementsystem.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
	
	@Query("SELECT s FROM Student s WHERE s.email = :email AND s.password = :password")
    Optional<Student> verifyByEmailAndPassword(String email, String password);

}
