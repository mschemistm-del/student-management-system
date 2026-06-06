package task_of_graduation.service_impl;

import task_of_graduation.entity.Teacher;
import task_of_graduation.repository.TeacherRepository;
import task_of_graduation.service.TeacherService;

import java.util.List;

public class TeacherServiceImpl implements TeacherService {
    private TeacherRepository teacherRepository = new TeacherRepository();

    @Override
    public void addTeacher(Teacher teacher) {
        teacherRepository.save(teacher);
    }

    @Override
    public void deleteTeacher(Long id) {
        teacherRepository.delete(id);
    }

    @Override
    public List<Teacher> findAll() {
        return teacherRepository.findAll();
    }

    public Teacher findById(long teacherId) {return teacherRepository.findById(teacherId);

    }
}
