package task_of_graduation.service_impl;

import task_of_graduation.entity.Course;
import task_of_graduation.repository.CourseRepository;
import task_of_graduation.service.CourseService;

import java.util.List;

public class CourseServiceImpl implements CourseService {
    private CourseRepository courseRepository=new CourseRepository();
    public void addCourse(Course course) {
       courseRepository.save(course);
    }

    @Override
    public void deleteCourse(Long id) {
      courseRepository.delete(id);
    }

    @Override
    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    public void addCourse() {
    }

    public void deleteCourse() {
    }
}
