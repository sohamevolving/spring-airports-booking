package com.telusko.springsecdemo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

	
	
	public Student() {
		super();
	}
	
	
	
	public Student(int id, String name, String tech) {
		super();
		this.id = id;
		this.name = name;
		this.tech = tech;
	}



	private int id;
	private String name;
	private String tech;
	
}
