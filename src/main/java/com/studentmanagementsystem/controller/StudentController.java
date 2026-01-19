package com.studentmanagementsystem.controller;

import java.util.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RestController;

import com.studentmanagementsystem.entity.Student;
import com.studentmanagementsystem.service.StudentService;
import com.studentmanagementsystemd.dto.ResponseStructure;

@RestController
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@PostMapping(value = "/saveStudent")
	public ResponseEntity<ResponseStructure<Student>> saveStudent(@RequestBody Student student){
		return studentService.saveStudent(student);
	}
	
	@GetMapping(value = "/getAllStudenet")
	public ResponseEntity<ResponseStructure<List<Student>>> getAllStudent(){
		return studentService.getAllStudent();
	}
	
	@GetMapping(value = "/getById/{id}")
	public ResponseEntity<ResponseStructure<Optional<Student>>> findById(@PathVariable int id){
		return studentService.findById(id);
		
	}
	
	@PostMapping("/verifyByEmail")
	public ResponseEntity<ResponseStructure<Optional<Student>>> verifyByEmailAndPassword(
	        @RequestBody Student student) {

	    return studentService.verifyByEmailAndPassword(
	            student.getEmail(),
	            student.getPassword()
	    );
	}

	
	
	@DeleteMapping(value = "/deleteById/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteStudentById(@PathVariable int id){
		return studentService.deleteStudentById(id);
	}

	
	
	
	
	
}
