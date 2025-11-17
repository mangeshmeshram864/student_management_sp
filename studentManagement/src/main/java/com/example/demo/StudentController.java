package com.example.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

	@PostMapping("addStudent")
	String addStudent(@RequestBody Student s)
	{
		
		
		if(s.getAge() >10  )
		{
			return s.getName() + " u r not eligible " ;
		}
			
		return s.getName() + " u r added ";
		
		
	}	
	
}


class Student{
	
	
	private String name ;
	private String email ;
	private int age ;
	
	
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	
	
	
}