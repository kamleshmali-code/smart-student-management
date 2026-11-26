package com.example.demo.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.demo.entity.Student;
import com.example.demo.repo.StudentRepository;

@WebMvcTest(StudentController.class)
public class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StudentRepository studentRepository;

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

        mockMvc.perform(get("/api/students"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.length()").value(2))

                .andExpect(jsonPath("$[0].name").value("Kamlesh"))

                .andExpect(jsonPath("$[1].name").value("Rahul"));
    }
}