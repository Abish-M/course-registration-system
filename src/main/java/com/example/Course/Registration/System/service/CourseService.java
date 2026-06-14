package com.example.Course.Registration.System.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.Course.Registration.System.model.Course;
import com.example.Course.Registration.System.model.CourseRegistry;
import com.example.Course.Registration.System.repository.CourseRegistryRepo;
import com.example.Course.Registration.System.repository.CourseRepo;

@Service
public class CourseService {
	
	@Autowired
	CourseRepo courseRepo;
	
	@Autowired
	CourseRegistryRepo courseRegistryrepo;
	
	public List<Course> availableCourses() {
		
		return courseRepo.findAll();
		
	}
	
	public List<CourseRegistry> enrolledStudents() {
		return courseRegistryrepo.findAll();
	}

	public void enrollCourse(String name, String emailId, String courseName) {
		// TODO Auto-generated method stub
		CourseRegistry courseRegistry = new CourseRegistry(name,emailId,courseName);
				
				courseRegistryrepo.save(courseRegistry);
		
	}
	


}
