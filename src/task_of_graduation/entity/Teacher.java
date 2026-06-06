package task_of_graduation.entity;

import task_of_graduation.enums.Role;

import java.util.ArrayList;
import java.util.List;

public class Teacher extends User{
    private String department;
    private List<Course> courseList;

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public List<Course> getCourseList() {
        return courseList;
    }

    public void setCourseList(List<Course> courseList) {
        this.courseList = courseList;
    }

    public Teacher(long id, String firstName, String lastName, String email, String password, Role role, String department) {
        super(id, firstName, lastName, email, password, role);
        this.department = department;
        this.courseList = courseList;
        this.department = department;
        this.courseList = new ArrayList<>();
    }

}
