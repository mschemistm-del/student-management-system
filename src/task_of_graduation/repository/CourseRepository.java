package task_of_graduation.repository;

import task_of_graduation.entity.Course;
import task_of_graduation.exception.CourseNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class CourseRepository {
    private List<Course> courseList=new ArrayList<>();
    public void save(Course course) { courseList.add(course); }

    public void delete(Long id) {
        courseList.removeIf(t -> t.getId() == id);

    }
        public Course findById(Long id){
            return courseList.stream()
                    .filter(c -> c.getId().equals(id))
                    .findFirst()
                    .orElseThrow(()->new CourseNotFoundException("COURSE BULUNMADI:"+ id));
        }
    public List<Course> findAll() {
        return courseList;
    }


}
