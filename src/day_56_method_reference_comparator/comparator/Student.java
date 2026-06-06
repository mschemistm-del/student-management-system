package day_56_method_reference_comparator.comparator;

public class Student {
    private String name;
    private String lastName;
    private int studentID;

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Student{");
        sb.append("name='").append(name).append('\'');
        sb.append(", lastName='").append(lastName).append('\'');
        sb.append(", studentID=").append(studentID);
        sb.append('}');
        return sb.toString();
    }

    public Student(String name, String lastName, int studentID) {
        this.name=name;
        this.lastName=lastName;
        this.studentID=studentID;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }
}
