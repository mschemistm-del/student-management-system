package day47_oop_part7_polynorphizm.company;

public abstract class Person {
    String name;
    String gender;
    int age;
    String branch;

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Person{");
        sb.append("name='").append(name).append('\'');
        sb.append(", gender='").append(gender).append('\'');
        sb.append(", age=").append(age);
        sb.append(", branch='").append(branch).append('\'');
        sb.append('}');
        return sb.toString();
    }

    public Person(String name, String gender, int age, String branch) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.branch = branch;
    }
}
