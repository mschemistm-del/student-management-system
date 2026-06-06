package task_of_graduation.repository;

import task_of_graduation.entity.Teacher;
import task_of_graduation.exception.UserNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class TeacherRepository {
    private List<Teacher> teachers=new ArrayList<>();
    public void save(Teacher teacher){
        teachers.add(teacher);
    }
    public void delete(Long id){
        teachers.removeIf(t->t.getId()==id);
    }

    public Teacher findById(Long id){
        return teachers.stream()
                .filter(t->t.getId()==id)
                .findFirst()
                .orElseThrow(()->new UserNotFoundException("öĞRETMEN BULUNAMADI:"+id));
    }
    public List<Teacher>findAll() {
        return teachers;
    }
    }

