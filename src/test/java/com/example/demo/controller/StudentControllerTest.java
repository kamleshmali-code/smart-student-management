package com.example.demo.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.demo.entity.Student;
import com.example.demo.repo.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.PageRequest;

@WebMvcTest(StudentController.class)
public class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StudentRepository studentRepository;
    
    private Student createStudent(
            int id,
            String name,
            String course,
            double fees) {

        Student student = new Student();

        student.setId(id);
        student.setName(name);
        student.setCourse(course);
        student.setFees(fees);

        return student;
    }

    @Test
    public void testGetAllStudents() throws Exception {

        Student s1 = new Student();
        s1.setId(1);
        s1.setName("Kamlesh");
        s1.setCourse("BCA");
        s1.setFees(25000);

        Student s2 = new Student();
        s2.setId(2);
        s2.setName("Rahul");
        s2.setCourse("BBA");
        s2.setFees(30000);

        when(studentRepository.findAll())
                .thenReturn(Arrays.asList(s1, s2));

        mockMvc.perform(get("/studentapi/students"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.length()").value(2))

                .andExpect(jsonPath("$[0].name").value("Kamlesh"))

                .andExpect(jsonPath("$[1].name").value("Rahul"));
    }
    
    @Test
    public void testGetAllStudentsEmpty() throws Exception {

        when(studentRepository.findAll())
                .thenReturn(Arrays.asList());

        mockMvc.perform(get("/studentapi/students"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.length()").value(0));
    }
    
    @Test
    public void testSaveStudent() throws Exception {

        Student student = createStudent(
                1, "Amit", "MCA", 60000
        );

        when(studentRepository.save(any(Student.class)))
                .thenReturn(student);

        mockMvc.perform(post("/studentapi/save")

                .contentType(MediaType.APPLICATION_JSON)

                .content("""
                    {
                        "name": "Amit",
                        "course": "MCA",
                        "fees": 60000
                    }
                    """))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.name").value("Amit"))

                .andExpect(jsonPath("$.course").value("MCA"))

                .andExpect(jsonPath("$.fees").value(60000));
    }
    
    @Test
    public void testGetStudentById() throws Exception {

        Student student = createStudent(
                1, "Kamlesh", "BCA", 25000
        );

        when(studentRepository.findById(1))
                .thenReturn(Optional.of(student));

        mockMvc.perform(get("/studentapi/students/1"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.id").value(1))

                .andExpect(jsonPath("$.name").value("Kamlesh"))

                .andExpect(jsonPath("$.course").value("BCA"));
    }
    
    @Test
    public void testDeleteStudent() throws Exception {

        when(studentRepository.existsById(1))
                .thenReturn(true);

        doNothing().when(studentRepository).deleteById(1);

        mockMvc.perform(delete("/studentapi/student/1"))

                .andExpect(status().isOk())

                .andExpect(content().string(
                        "Student Deleted Successfully...!"
                ));

        verify(studentRepository, times(1))
                .deleteById(1);
    }
    
    @Test
    public void testDeleteStudentNotFound() throws Exception {

        when(studentRepository.existsById(100))
                .thenReturn(false);

        mockMvc.perform(delete("/studentapi/student/100"))

                .andExpect(status().isOk())

                .andExpect(content().string("Student Not Found"));

        verify(studentRepository, never())
                .deleteById(100);
    }
    
    @Test
    public void testUpdateStudent() throws Exception {

        Student oldStudent = createStudent(
                1, "Kamlesh", "BCA", 25000
        );

        Student updatedStudent = createStudent(
                1, "Kamlesh Mali", "MCA", 60000
        );

        when(studentRepository.findById(1))
                .thenReturn(Optional.of(oldStudent));

        when(studentRepository.save(any(Student.class)))
                .thenReturn(updatedStudent);

        mockMvc.perform(put("/studentapi/update/1")

                .contentType(MediaType.APPLICATION_JSON)

                .content("""
                    {
                        "name": "Kamlesh Mali",
                        "course": "MCA",
                        "fees": 60000
                    }
                    """))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.id").value(1))

                .andExpect(jsonPath("$.name").value("Kamlesh Mali"))

                .andExpect(jsonPath("$.course").value("MCA"))

                .andExpect(jsonPath("$.fees").value(60000));
    }
    
    @Test
    public void testUpdateStudentNotFound() throws Exception {

        when(studentRepository.findById(100))
                .thenReturn(Optional.empty());

        mockMvc.perform(put("/studentapi/update/100")

                .contentType(MediaType.APPLICATION_JSON)

                .content("""
                    {
                        "name": "Amit",
                        "course": "MCA",
                        "fees": 60000
                    }
                    """))

                .andExpect(status().is5xxServerError());
    }
    
    @Test
    public void testSearchStudentByName() throws Exception {

        Student student = createStudent(
                1, "Kamlesh", "BCA", 25000
        );

        when(studentRepository.findByName("Kamlesh"))
                .thenReturn(Arrays.asList(student));

        mockMvc.perform(get("/studentapi/search/Kamlesh"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.length()").value(1))

                .andExpect(jsonPath("$[0].name").value("Kamlesh"));
    }
    
    @Test
    public void testSearchDerived() throws Exception {

        Student s1 = createStudent(1, "Kamlesh", "BCA", 25000);
        Student s2 = createStudent(2, "Rahul", "BCA", 30000);

        when(studentRepository.findByCourse("BCA"))
                .thenReturn(Arrays.asList(s1, s2));

        mockMvc.perform(get("/studentapi/search/derived/BCA"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.length()").value(2))

                .andExpect(jsonPath("$[0].course").value("BCA"))

                .andExpect(jsonPath("$[1].course").value("BCA"));
    }
    
    @Test
    public void testSearchCustom() throws Exception {

        Student student = createStudent(
                1, "Priya", "MCA", 60000
        );

        when(studentRepository.searchByCourse("MCA"))
                .thenReturn(Arrays.asList(student));

        mockMvc.perform(get("/studentapi/search/custom/MCA"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.length()").value(1))

                .andExpect(jsonPath("$[0].name").value("Priya"))

                .andExpect(jsonPath("$[0].course").value("MCA"));
    }
    
    @Test
    public void testSearchNative() throws Exception {

        Student student = createStudent(
                1, "Amit", "BBA", 35000
        );

        when(studentRepository.searchByCourseNative("BBA"))
                .thenReturn(Arrays.asList(student));

        mockMvc.perform(get("/studentapi/search/native/BBA"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.length()").value(1))

                .andExpect(jsonPath("$[0].name").value("Amit"))

                .andExpect(jsonPath("$[0].course").value("BBA"));
    }
    
    @Test
    public void testStudentCount() throws Exception {

        when(studentRepository.count())
                .thenReturn(10L);

        mockMvc.perform(get("/studentapi/students/count"))

                .andExpect(status().isOk())

                .andExpect(content().string("10"));
    }
    
    @Test
    public void testPagination() throws Exception {

        Student s1 = createStudent(1, "Kamlesh", "BCA", 25000);
        Student s2 = createStudent(2, "Rahul", "BBA", 30000);

        List<Student> students = Arrays.asList(s1, s2);

        Page<Student> studentPage = new PageImpl<>(
                students,
                PageRequest.of(0, 2),
                2
        );

        when(studentRepository.findAll(any(Pageable.class)))
                .thenReturn(studentPage);

        mockMvc.perform(get("/studentapi/students/page")
                .param("page", "0")
                .param("size", "2"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.content.length()").value(2))

                .andExpect(jsonPath("$.totalElements").value(2));
    }
    
    @Test
    public void testEmptyPagination() throws Exception {

        Page<Student> emptyPage = new PageImpl<>(
                Arrays.asList(),
                PageRequest.of(0, 2),
                0
        );

        when(studentRepository.findAll(any(Pageable.class)))
                .thenReturn(emptyPage);

        mockMvc.perform(get("/studentapi/students/page")
                .param("page", "0")
                .param("size", "2"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.content.length()").value(0))

                .andExpect(jsonPath("$.totalElements").value(0));
    }
    
    @Test
    public void testPaginationSortingAscending() throws Exception {

        Student s1 = createStudent(1, "Amit", "BCA", 25000);
        Student s2 = createStudent(2, "Rahul", "BBA", 30000);

        Page<Student> page = new PageImpl<>(
                Arrays.asList(s1, s2),
                PageRequest.of(0, 2),
                2
        );

        when(studentRepository.findAll(any(Pageable.class)))
                .thenReturn(page);

        mockMvc.perform(get("/studentapi/students/page-sort")
                .param("page", "0")
                .param("size", "2")
                .param("field", "name")
                .param("direction", "asc"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.content.length()").value(2));
    }
    
    @Test
    public void testPaginationSortingDescending() throws Exception {

        Student s1 = createStudent(1, "Rahul", "BBA", 30000);
        Student s2 = createStudent(2, "Amit", "BCA", 25000);

        Page<Student> page = new PageImpl<>(
                Arrays.asList(s1, s2),
                PageRequest.of(0, 2, Sort.by("name").descending()),
                2
        );

        when(studentRepository.findAll(any(Pageable.class)))
                .thenReturn(page);

        mockMvc.perform(get("/studentapi/students/page-sort")
                .param("page", "0")
                .param("size", "2")
                .param("field", "name")
                .param("direction", "desc"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.content.length()").value(2));
    }
}