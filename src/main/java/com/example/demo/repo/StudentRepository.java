package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{

	List<Student> findByName(String name);
	
	 // 1. Derived Query Method
    List<Student> findByCourse(String course);

    // 2. JPQL Custom Query
    @Query("SELECT s FROM Student s WHERE s.course = :course")
    List<Student> searchByCourse(@Param("course") String course);

    // 3. Native SQL Query
    @Query(value = "SELECT * FROM student WHERE course = :course", nativeQuery = true)
    List<Student> searchByCourseNative(@Param("course") String course);
	
	
}
