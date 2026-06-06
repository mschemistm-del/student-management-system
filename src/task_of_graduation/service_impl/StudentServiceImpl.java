package task_of_graduation.service_impl;

import task_of_graduation.entity.Student;
import task_of_graduation.repository.StudentRepository;
import task_of_graduation.service.StudentService;

import java.util.List;

public class StudentServiceImpl implements StudentService {
    private StudentRepository studentRepository = new StudentRepository();

    @Override
    public void addStudent(Student student) {
        studentRepository.save(student);

    }

    @Override
    public void deleteStudent(Long id) {
       studentRepository.delete(id);
    }

    @Override
    public void updateStudent(Student student) {
        deleteStudent(student.getId());
        addStudent(student);

    }

    @Override
    public Student findById(Long id) {
        return studentRepository.findById(id);
    }

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }
}
