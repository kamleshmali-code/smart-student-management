package com.example.demo.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.mockito.ArgumentCaptor;

import com.example.demo.config.SecurityConfig;
import com.example.demo.entity.Student;
import com.example.demo.repo.StudentRepository;
import com.example.demo.repo.AppUserRepository;

@WebMvcTest(StudentController.class)
@Import(SecurityConfig.class)
class StudentControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private StudentRepository studentRepository;

	// Keep this mock if your application has a createAdmin()
	// configuration method that requires AppUserRepository.
	@MockitoBean
	private AppUserRepository appUserRepository;
	
	// Reusable Student object
	private Student createStudent(int id, String name, String course, double fees) {

		Student student = new Student();
		student.setId(id);
		student.setName(name);
		student.setCourse(course);
		student.setFees(fees);

		return student;
	}

	 @Test
	    void testStudentApi() throws Exception {

	        when(studentRepository.findAll())
	                .thenReturn(List.of());

	        mockMvc.perform(get("/studentapi/students"))
	                .andExpect(status().isOk())
	                .andExpect(content().json("[]"));
	    }
	 
	 
//	// 1. GET ALL STUDENTS
//	@Test
//	void testGetAllStudents() throws Exception {
//
//		Student s1 = createStudent(1, "Kamlesh", "BCA", 25000);
//		Student s2 = createStudent(2, "Rahul", "BBA", 30000);
//
//		when(studentRepository.findAll()).thenReturn(Arrays.asList(s1, s2));
//
//		mockMvc.perform(get("/studentapi/students")).andExpect(status().isOk())
//				.andExpect(jsonPath("$.length()").value(2)).andExpect(jsonPath("$[0].name").value("Kamlesh"))
//				.andExpect(jsonPath("$[1].name").value("Rahul"));
//
//		verify(studentRepository, times(1)).findAll();
//	}
//
//	// 2. GET ALL STUDENTS - EMPTY LIST
//	@Test
//	void testGetAllStudentsEmpty() throws Exception {
//
//		when(studentRepository.findAll()).thenReturn(List.of());
//
//		mockMvc.perform(get("/studentapi/students")).andExpect(status().isOk())
//				.andExpect(jsonPath("$.length()").value(0));
//	}
//
//	// 3. SAVE STUDENT
//	@Test
//	void testSaveStudent() throws Exception {
//
//		Student student = createStudent(1, "Amit", "MCA", 60000);
//
//		when(studentRepository.save(any(Student.class))).thenReturn(student);
//
//		mockMvc.perform(post("/studentapi/save").contentType(MediaType.APPLICATION_JSON).content("""
//				{
//				    "name": "Amit",
//				    "course": "MCA",
//				    "fees": 60000
//				}
//				""")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1))
//				.andExpect(jsonPath("$.name").value("Amit")).andExpect(jsonPath("$.course").value("MCA"))
//				.andExpect(jsonPath("$.fees").value(60000));
//
//		verify(studentRepository, times(1)).save(any(Student.class));
//	}
//
//	// 4. GET STUDENT BY ID
//	@Test
//	void testGetStudentById() throws Exception {
//
//		Student student = createStudent(1, "Kamlesh", "BCA", 25000);
//
//		when(studentRepository.findById(1)).thenReturn(Optional.of(student));
//
//		mockMvc.perform(get("/studentapi/students/1")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1))
//				.andExpect(jsonPath("$.name").value("Kamlesh")).andExpect(jsonPath("$.course").value("BCA"))
//				.andExpect(jsonPath("$.fees").value(25000));
//	}
//
//	// 5. DELETE STUDENT
//	@Test
//	void testDeleteStudent() throws Exception {
//
//		when(studentRepository.existsById(1)).thenReturn(true);
//
//		mockMvc.perform(delete("/studentapi/student/1")).andExpect(status().isOk())
//				.andExpect(content().string("Student Deleted Successfully...!"));
//
//		verify(studentRepository, times(1)).deleteById(1);
//	}
//
//	// 6. DELETE STUDENT - NOT FOUND
//	@Test
//	void testDeleteStudentNotFound() throws Exception {
//
//		when(studentRepository.existsById(100)).thenReturn(false);
//
//		mockMvc.perform(delete("/studentapi/student/100")).andExpect(status().isOk())
//				.andExpect(content().string("Student Not Found"));
//
//		verify(studentRepository, never()).deleteById(100);
//	}
//
//	// 7. UPDATE STUDENT
//	@Test
//	void testUpdateStudent() throws Exception {
//
//		Student oldStudent = createStudent(1, "Kamlesh", "BCA", 25000);
//
//		Student updatedStudent = createStudent(1, "Kamlesh Mali", "MCA", 60000);
//
//		when(studentRepository.findById(1)).thenReturn(Optional.of(oldStudent));
//
//		when(studentRepository.save(any(Student.class))).thenReturn(updatedStudent);
//
//		mockMvc.perform(put("/studentapi/update/1").contentType(MediaType.APPLICATION_JSON).content("""
//				{
//				    "name": "Kamlesh Mali",
//				    "course": "MCA",
//				    "fees": 60000
//				}
//				""")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1))
//				.andExpect(jsonPath("$.name").value("Kamlesh Mali")).andExpect(jsonPath("$.course").value("MCA"))
//				.andExpect(jsonPath("$.fees").value(60000));
//
//		verify(studentRepository).findById(1);
//		verify(studentRepository).save(any(Student.class));
//	}
//
//	// 8. UPDATE STUDENT - NOT FOUND
//	@Test
//	void testUpdateStudentNotFound() throws Exception {
//
//		when(studentRepository.findById(100)).thenReturn(Optional.empty());
//
//		mockMvc.perform(put("/studentapi/update/100").contentType(MediaType.APPLICATION_JSON).content("""
//				{
//				    "name": "Amit",
//				    "course": "MCA",
//				    "fees": 60000
//				}
//				""")).andExpect(status().is5xxServerError());
//
//		verify(studentRepository, never()).save(any(Student.class));
//	}
//
//	// 9. SEARCH STUDENT BY NAME
//	@Test
//	void testSearchStudentByName() throws Exception {
//
//		Student student = createStudent(1, "Kamlesh", "BCA", 25000);
//
//		when(studentRepository.findByName("Kamlesh")).thenReturn(List.of(student));
//
//		mockMvc.perform(get("/studentapi/search/Kamlesh")).andExpect(status().isOk())
//				.andExpect(jsonPath("$.length()").value(1)).andExpect(jsonPath("$[0].name").value("Kamlesh"));
//	}
//
//	// 10. DERIVED QUERY
//	@Test
//	void testSearchDerived() throws Exception {
//
//		Student s1 = createStudent(1, "Kamlesh", "BCA", 25000);
//		Student s2 = createStudent(2, "Rahul", "BCA", 30000);
//
//		when(studentRepository.findByCourse("BCA")).thenReturn(Arrays.asList(s1, s2));
//
//		mockMvc.perform(get("/studentapi/search/derived/BCA")).andExpect(status().isOk())
//				.andExpect(jsonPath("$.length()").value(2)).andExpect(jsonPath("$[0].course").value("BCA"))
//				.andExpect(jsonPath("$[1].course").value("BCA"));
//	}
//
//	// 11. JPQL CUSTOM QUERY
//	@Test
//	void testSearchCustom() throws Exception {
//
//		Student student = createStudent(1, "Priya", "MCA", 60000);
//
//		when(studentRepository.searchByCourse("MCA")).thenReturn(List.of(student));
//
//		mockMvc.perform(get("/studentapi/search/custom/MCA")).andExpect(status().isOk())
//				.andExpect(jsonPath("$.length()").value(1)).andExpect(jsonPath("$[0].name").value("Priya"))
//				.andExpect(jsonPath("$[0].course").value("MCA"));
//	}
//
//	// 12. NATIVE SQL QUERY
//	@Test
//	void testSearchNative() throws Exception {
//
//		Student student = createStudent(1, "Amit", "BBA", 35000);
//
//		when(studentRepository.searchByCourseNative("BBA")).thenReturn(List.of(student));
//
//		mockMvc.perform(get("/studentapi/search/native/BBA")).andExpect(status().isOk())
//				.andExpect(jsonPath("$.length()").value(1)).andExpect(jsonPath("$[0].name").value("Amit"))
//				.andExpect(jsonPath("$[0].course").value("BBA"));
//	}
//
//	// 13. STUDENT COUNT
//	@Test
//	void testStudentCount() throws Exception {
//
//		when(studentRepository.count()).thenReturn(10L);
//
//		mockMvc.perform(get("/studentapi/students/count")).andExpect(status().isOk()).andExpect(content().string("10"));
//	}
//
//	// 14. PAGINATION
//	@Test
//	void testPagination() throws Exception {
//
//		Student s1 = createStudent(1, "Kamlesh", "BCA", 25000);
//		Student s2 = createStudent(2, "Rahul", "BBA", 30000);
//
//		Page<Student> studentPage = new PageImpl<>(Arrays.asList(s1, s2), PageRequest.of(0, 2), 2);
//
//		when(studentRepository.findAll(any(Pageable.class))).thenReturn(studentPage);
//
//		mockMvc.perform(get("/studentapi/students/page").param("page", "0").param("size", "2"))
//				.andExpect(status().isOk()).andExpect(jsonPath("$.content.length()").value(2))
//				.andExpect(jsonPath("$.totalElements").value(2));
//	}
//
//	// 15. EMPTY PAGINATION
//	@Test
//	void testEmptyPagination() throws Exception {
//
//		Page<Student> emptyPage = new PageImpl<>(List.of(), PageRequest.of(0, 2), 0);
//
//		when(studentRepository.findAll(any(Pageable.class))).thenReturn(emptyPage);
//
//		mockMvc.perform(get("/studentapi/students/page").param("page", "0").param("size", "2"))
//				.andExpect(status().isOk()).andExpect(jsonPath("$.content.length()").value(0))
//				.andExpect(jsonPath("$.totalElements").value(0));
//	}
//
//	// 16. PAGINATION - ASCENDING SORT
//	@Test
//	void testPaginationSortingAscending() throws Exception {
//
//		Student s1 = createStudent(1, "Amit", "BCA", 25000);
//		Student s2 = createStudent(2, "Rahul", "BBA", 30000);
//
//		Page<Student> page = new PageImpl<>(Arrays.asList(s1, s2), PageRequest.of(0, 2, Sort.by("name").ascending()),
//				2);
//
//		when(studentRepository.findAll(any(Pageable.class))).thenReturn(page);
//
//		mockMvc.perform(get("/studentapi/students/page-sort").param("page", "0").param("size", "2")
//				.param("field", "name").param("direction", "asc")).andExpect(status().isOk())
//				.andExpect(jsonPath("$.content.length()").value(2));
//
//		ArgumentCaptor<Pageable> captor = ArgumentCaptor.forClass(Pageable.class);
//
//		verify(studentRepository).findAll(captor.capture());
//
//		assert captor.getValue().getSort().getOrderFor("name").isAscending();
//	}
//
//	// 17. PAGINATION - DESCENDING SORT
//	@Test
//	void testPaginationSortingDescending() throws Exception {
//
//		Student s1 = createStudent(1, "Rahul", "BBA", 30000);
//		Student s2 = createStudent(2, "Amit", "BCA", 25000);
//
//		Page<Student> page = new PageImpl<>(Arrays.asList(s1, s2), PageRequest.of(0, 2, Sort.by("name").descending()),
//				2);
//
//		when(studentRepository.findAll(any(Pageable.class))).thenReturn(page);
//
//		mockMvc.perform(get("/studentapi/students/page-sort").param("page", "0").param("size", "2")
//				.param("field", "name").param("direction", "desc")).andExpect(status().isOk())
//				.andExpect(jsonPath("$.content.length()").value(2));
//
//		ArgumentCaptor<Pageable> captor = ArgumentCaptor.forClass(Pageable.class);
//
//		verify(studentRepository).findAll(captor.capture());
//
//		assert captor.getValue().getSort().getOrderFor("name").isDescending();
//	}
}
