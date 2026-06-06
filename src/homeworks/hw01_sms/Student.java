package homeworks.hw01_sms;

public class Student {
    public int id;
    String firstname;
    String lastname;
    int age;
    char gender;

    public Student(int id, String firstname, String lastname, int age, char gender) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.age = age;
        this.gender = gender;  //cons oluşturduk
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", firstname='" + firstname + '\'' +
                ", lastname='" + lastname + '\'' +
                ", age=" + age +
                ", gender=" + gender +
                '}';   //toString metodu oluşturduk
    }
}
