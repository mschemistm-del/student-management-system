package task_of_graduation.service;

import task_of_graduation.entity.Teacher;

import java.util.List;

public interface TeacherService {
    void addTeacher(Teacher teacher);
    void deleteTeacher(Long id);
    List<Teacher> findAll();
}
