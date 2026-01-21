package com.example.demo.entities;


import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.GenerationType;
import jakarta.persistence.GeneratedValue;


@Entity
@Table(name = "student", schema = "student")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {
	
	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name = "first_name" , nullable = false , length = 40)
	private String firstName;
	
	@Column(name = "last_name" , nullable = false , length = 40)
	private String lastName;
	
	@Column(name = "birth_of_date" , nullable = true)
	private Date birthOfDate;
}
