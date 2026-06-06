package task_of_graduation.entity;

import task_of_graduation.enums.Role;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Student extends User {
    private String studentNumber;
    private List<Course> courseList;
    private Map<Course, Integer> grades;
    public Map<Course, Integer> getGrades() {
        return grades;
    }

    public void setGrades(Map<Course, Integer> grades) {
        this.grades = grades;
    }




    public Student(long id, String firstName, String lastName, String email, String password, Role role, String studentNumber) {
        super(id, firstName, lastName, email, password, role);
        this.studentNumber = studentNumber;
        this.courseList = new ArrayList<>();
        this.grades = new HashMap<>();

    }



    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public List<Course> getCourseList() {
        return courseList;
    }

    public void setCourseList(List<Course> courseList) {
        this.courseList = courseList;
    }




}
