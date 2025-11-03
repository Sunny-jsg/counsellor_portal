package in.sunny.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sunny.entities.Course;



public interface CourseRepo extends JpaRepository<Course, Integer>{

}