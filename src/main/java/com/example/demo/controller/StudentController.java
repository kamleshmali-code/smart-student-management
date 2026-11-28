package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.repo.StudentRepository;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("studentapi/")
@Tag(name = "User Management", description = "Endpoints for managing users")
public class StudentController {

	 private final  StudentRepository studentRepository;
	 
	 public StudentController(StudentRepository studentRepository) {
	        this.studentRepository = studentRepository;
	    }

	 
	    @GetMapping("/students")
	    public List<Student> getAllStudents() {
	    	return studentRepository.findAll();
	    }
	    
	    @PostMapping("/save")
	    public Student addStudent( @RequestBody Student student) {
	    	return studentRepository.save(student);
	    }
	    
	    @GetMapping("/students/{id}")
	    @Operation(summary = "Get user by ID", description = "Returns a single user object")
	    @ApiResponse(responseCode = "200", description = "User found")
	    @ApiResponse(responseCode = "404", description = "User not found")
	    public Optional<Student> getStudentById(@PathVariable int id) {
	    	
	    	 Optional<Student> student= studentRepository.findById(id);
	    	
	    	return student;
	    }
	    
	    @DeleteMapping("student/{id}")
	    public String deleteStudentById(@PathVariable int id) {
	    	
	    	if(studentRepository.existsById(id)) {
	    		studentRepository.deleteById(id);
	    		return "Student Deleted Successfully...!";
	    	}
	    	
	    	return "Student Not Found";
	    }
	    
	    
	    @PutMapping("update/{id}")
	    public Student updateStudentById(@PathVariable int id,@RequestBody Student newStudent) {
	    	
	    	 Student student= studentRepository.findById(id).orElseThrow( () -> new RuntimeException(" Student Not Found..."));
	    	student.setName(newStudent.getName());
	    	student.setCourse(newStudent.getCourse());
	    	student.setFees(newStudent.getFees());
	    	
	    	return studentRepository.save(student);
	    }
	    
	    
	    @GetMapping("search/{name}")
	    public List<Student> searchStudentByName(@PathVariable String name) {
	    	return studentRepository.findByName(name);
	    }
	    
	    
	    // 1. Derived Query Method
	    @GetMapping("/search/derived/{course}")
	    public List<Student> searchDerived(@PathVariable String course) {

	        return studentRepository.findByCourse(course);
	    }

	    // 2. JPQL Custom Query
	    @GetMapping("/search/custom/{course}")
	    public List<Student> searchCustom(@PathVariable String course) {

	        return studentRepository.searchByCourse(course);
	    }

	    // 3. Native SQL Query
	    @GetMapping("/search/native/{course}")
	    public List<Student> searchNative(@PathVariable String course) {

	        return studentRepository.searchByCourseNative(course);
	    }
	    
	    @GetMapping("/students/count")
	    public long getStudentCount() {

	        return studentRepository.count();

	    }
	    
	    @GetMapping("/students/page")
	    public Page<Student> getStudentsByPage(
	            @RequestParam int page,
	            @RequestParam int size) {

	        Pageable pageable = PageRequest.of(page, size);

	        return studentRepository.findAll(pageable);
	    }
	    
	    @GetMapping("/students/page-sort")
	    public Page<Student> getStudents(
	            @RequestParam int page,
	            @RequestParam int size,
	            @RequestParam String field,
	            @RequestParam(defaultValue = "asc") String direction) {

	        Sort sort = direction.equalsIgnoreCase("desc")
	                ? Sort.by(field).descending()
	                : Sort.by(field).ascending();

	        Pageable pageable = PageRequest.of(page, size, sort);

	        return studentRepository.findAll(pageable);
	    }
}
