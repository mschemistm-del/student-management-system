package task_of_graduation.repository;

import task_of_graduation.entity.Student;
import task_of_graduation.exception.UserNotFoundException;

import java.util.ArrayList;
import java.util.List;
public class StudentRepository {
    private List<Student> students = new ArrayList<>() ;
        public void save(Student student) {
            students.add(student);
        }

        public void delete(Long id) {
            students.removeIf(s -> s.getId() == id);

        }

        public Student findById(Long id) {
            return students.stream()
                    .filter(s -> s.getId() == id)
                    .findFirst()
                    .orElseThrow(() -> new UserNotFoundException("Öğrenci bulunamadı: " + id));

        }

        public List<Student> findAll() {
            return students;
        }
    }



