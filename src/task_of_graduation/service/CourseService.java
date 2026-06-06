package task_of_graduation.service;

import task_of_graduation.entity.Course;

import java.util.List;

public interface CourseService {
    void addCourse(Course course);
    void deleteCourse(Long id);
    List<Course> findAll();

}
