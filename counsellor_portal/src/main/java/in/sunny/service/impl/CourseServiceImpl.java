package in.sunny.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sunny.entities.Course;
import in.sunny.repo.CourseRepo;
import in.sunny.service.CourseService;

@Service
public class CourseServiceImpl implements CourseService {
	
	@Autowired
	private CourseRepo courseRepo;

	@Override
	public List<Course> getCourses() {
		return courseRepo.findAll();
	}

}