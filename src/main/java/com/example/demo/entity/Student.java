package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="student")
@Data
public class Student {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@NotBlank(message = "Name is required")
	@Size(min = 3, max = 50,
	      message = "Name must be between 3 and 50 characters")
    private String name;
    
	@NotBlank(message = "course is required")
    private String course;
	
	@Positive(message = "Fees must be greater than zero")
    private double fees;



}
