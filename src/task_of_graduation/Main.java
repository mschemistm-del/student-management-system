package task_of_graduation;

import task_of_graduation.entity.Course;
import task_of_graduation.entity.Student;
import task_of_graduation.entity.Teacher;
import task_of_graduation.enums.Role;
import task_of_graduation.service_impl.CourseServiceImpl;
import task_of_graduation.service_impl.StudentServiceImpl;
import task_of_graduation.service_impl.TeacherServiceImpl;
import task_of_graduation.util.FileUtil;

import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;



public class Main {
    static Scanner scanner = new Scanner(System.in);
    static StudentServiceImpl studentService = new StudentServiceImpl();
    static TeacherServiceImpl teacherService = new TeacherServiceImpl();
    static CourseServiceImpl courseService = new CourseServiceImpl();


    public static void main(String[] args) throws UnsupportedEncodingException {
        System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
        // ÖĞRETMENLER
        Teacher t1 = new Teacher(1L, "Ali", "Yılmaz", "ali@school.com", "12345", Role.TEACHER, "Matematik");
        Teacher t2 = new Teacher(2L, "Ayşe", "Kaya", "ayse@school.com", "12345", Role.TEACHER, "Fizik");
        Teacher t3 = new Teacher(3L, "Mehmet", "Demir", "mehmet@school.com", "12345", Role.TEACHER, "Kimya");
        teacherService.addTeacher(t1);
        teacherService.addTeacher(t2);
        teacherService.addTeacher(t3);

// DERSLER
        Course c1 = new Course(1L, "Matematik", t1);
        Course c2 = new Course(2L, "Fizik", t2);
        Course c3 = new Course(3L, "Kimya", t3);
        Course c4 = new Course(4L, "Biyoloji", t1);
        Course c5 = new Course(5L, "Tarih", t2);
        courseService.addCourse(c1);
        courseService.addCourse(c2);
        courseService.addCourse(c3);
        courseService.addCourse(c4);
        courseService.addCourse(c5);

// ÖĞRENCİLER
        studentService.addStudent(new Student(1L, "Zeynep", "Arslan", "zeynep@gmail.com", "12345", Role.STUDENT, "ST1001"));
        studentService.addStudent(new Student(2L, "Fatma", "Çelik", "fatma@gmail.com", "12345", Role.STUDENT, "ST1002"));
        studentService.addStudent(new Student(3L, "Ahmet", "Yıldız", "ahmet@gmail.com", "12345", Role.STUDENT, "ST1003"));
        studentService.addStudent(new Student(4L, "Elif", "Şahin", "elif@gmail.com", "12345", Role.STUDENT, "ST1004"));
        studentService.addStudent(new Student(5L, "Burak", "Koç", "burak@gmail.com", "12345", Role.STUDENT, "ST1005"));
        studentService.addStudent(new Student(6L, "Selin", "Aydın", "selin@gmail.com", "12345", Role.STUDENT, "ST1006"));
        studentService.addStudent(new Student(7L, "Emre", "Kurt", "emre@gmail.com", "12345", Role.STUDENT, "ST1007"));
        studentService.addStudent(new Student(8L, "Hande", "Polat", "hande@gmail.com", "12345", Role.STUDENT, "ST1008"));
        studentService.addStudent(new Student(9L, "Murat", "Çetin", "murat@gmail.com", "12345", Role.STUDENT, "ST1009"));
        studentService.addStudent(new Student(10L, "Derya", "Erdoğan", "derya@gmail.com", "12345", Role.STUDENT, "ST1010"));
        System.out.println("===Öğrenci Yönetim Sistemi===");
        boolean running = true;
        while (running) {
            System.out.println("1-Login");
            System.out.println("2-Exit");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1 -> login();
                case 2 -> running = false;
            }

        }
        FileUtil.saveStudents(studentService.findAll());
        System.out.println("Veriler kaydedildi!");
    }

    public static void login() {
        System.out.println("Email: ");
        String email = scanner.next();
        System.out.println("password: ");
        String password = scanner.next();

        if (email.equals("admin@school.com") && password.equals("12345")) {
            System.out.println("Welcome Admin!");
            adminMenu();
        } else if (email.equals("teacher@school.com") && password.equals("12345")) {
            System.out.println("Welcome Teacher!");
            teacherMenu();
        } else if (email.equals("student@school.com") && password.equals("12345")) {
            System.out.println("Welcome Student!");
            studentMenu();
        } else {
            System.out.println("invalid credentials");
        }
    }

    public static void adminMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n=== Admin Menüsü ===");
            System.out.println("1- Add Student");
            System.out.println("2- Update Student");
            System.out.println("3- Delete Student");
            System.out.println("4- List Students");
            System.out.println("5- Add Teacher");
            System.out.println("6- Update Teacher");
            System.out.println("7- Delete Teacher");
            System.out.println("8- List Teachers");
            System.out.println("9- Add Course");
            System.out.println("10- Delete Course");
            System.out.println("11- List Courses");
            System.out.println("12- View All Grades");
            System.out.println("13- Logout");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> updateStudent();
                case 3 -> deleteStudent();
                case 4 -> listStudents();
                case 5 -> addTeacher();
                case 7 -> deleteTeacher();
                case 8 -> listTeachers();
                case 9 -> addCourse();
                case 10 -> deleteCourse();
                case 11 -> listCourses();
                case 12 -> viewAllGrades();
                case 13 -> running = false;
            }
        }
    }



    public static void addStudent() {
        System.out.println("ID: ");
        long id = scanner.nextLong();
        System.out.println("First Name: ");
        String firstName = scanner.next();
        System.out.println("Last Name: ");
        String lastName = scanner.next();
        System.out.print("Email: ");
        String email = scanner.next();
        System.out.print("Password: ");
        String password = scanner.next();
        System.out.print("Student Number: ");
        String studentNumber = scanner.next();

        Student student = new Student(id, firstName, lastName, email, password, Role.STUDENT, studentNumber);
        studentService.addStudent(student);
        System.out.println("öğrenci eklendi");
    }

    public static void updateStudent() {
        System.out.println("güncellenecek öğrencinin ID: ");
        long id = scanner.nextLong();
        System.out.println("First Name");
        String firstName = scanner.next();
        System.out.println("Last Name");
        String lastName = scanner.next();
        System.out.print("Email: ");
        String email = scanner.next();
        System.out.print("Password: ");
        String password = scanner.next();
        System.out.print("Student Number: ");
        String studentNumber = scanner.next();

        Student student = new Student(id, firstName, lastName, email, password, Role.STUDENT, studentNumber);
        studentService.updateStudent(student);
        System.out.println("Öğrenci güncellendi!");
    }

    public static void deleteStudent() {
        System.out.println("silinecek öğrencinin ID: ");
        long id = scanner.nextLong();
        studentService.deleteStudent(id);
        System.out.println("öğrenci silindi");

    }

    public static void listStudents() {
        List<Student> studentList = studentService.findAll();
        if (studentList.isEmpty()) {
            System.out.println("kayıtlı öğrenci yok!");
        } else {
            for (Student s : studentList) {
                System.out.println(s.getId() + "- " +
                        s.getFirstName() + " "
                        + s.getLastName() + "-" + s.getStudentNumber());

            }
        }
    }

    public static void addTeacher() {
        System.out.println("ID: ");
        long id = scanner.nextLong();
        System.out.println("First Name: ");
        String firstName = scanner.next();
        System.out.println("Last Name: ");
        String lastName = scanner.next();
        System.out.println("Email: ");
        String email = scanner.next();
        System.out.println("Password: ");
        String password = scanner.next();
        System.out.println("Department: ");
        String department = scanner.next();

        Teacher teacher = new Teacher(id, firstName, lastName, email, password, Role.TEACHER, department);
        teacherService.addTeacher(teacher);
        System.out.println("Öğretmen eklendi!");
    }

    public static void deleteTeacher() {
        System.out.println("Silinecek öğretmenin ID: ");
        long id = scanner.nextLong();
        teacherService.deleteTeacher(id);
        System.out.println("Öğretmen silindi!");
    }

    public static void listTeachers() {
        List<Teacher> teachers = teacherService.findAll();
        if (teachers.isEmpty()) {
            System.out.println("Kayıtlı öğretmen yok!");
        } else {
            for (Teacher t : teachers) {
                System.out.println(t.getId() + " - " +
                        t.getFirstName() + " " +
                        t.getLastName() + " - " +
                        t.getDepartment());
            }
        }
    }

    public static void addCourse() {
        System.out.println("ID: ");
        long id = scanner.nextLong();
        System.out.println("Course Name: ");
        String courseName = scanner.next();
        System.out.println("Teacher ID: ");
        long teacherId = scanner.nextLong();
        Teacher teacher = teacherService.findById(teacherId);
        Course course = new Course(id, courseName, teacher);
        courseService.addCourse(course);
        System.out.println("Ders eklendi!");
    }


    public static void deleteCourse() {
        System.out.println("Silinecek dersin ID: ");
        long id = scanner.nextLong();
        courseService.deleteCourse(id);
        System.out.println("Ders silindi!");
    }


        public static void listCourses() {
            List<Course> courses = courseService.findAll();
            if (courses.isEmpty()) {
                System.out.println("Kayıtlı ders yok!");
            } else {
                for (Course c : courses) {
                    System.out.println(c.getId() + " - " +
                            c.getCourseName() + " - " +
                            c.getTeacher().getFirstName() + " " +
                            c.getTeacher().getLastName());
                }

            }
        }

            public static void teacherMenu() {
                boolean running = true;
                while (running) {
                    System.out.println("\n=== Teacher Menüsü ===");
                    System.out.println("1- View Courses");
                    System.out.println("2- View Students");
                    System.out.println("3- Assign Grade");
                    System.out.println("4- Update Grade");
                    System.out.println("5- Course Average");
                    System.out.println("6- Logout");

                    int choice = scanner.nextInt();

                    switch (choice) {
                        case 1 -> listCourses();
                        case 2 -> listStudents();
                        case 6 -> running = false;
                    }
                }
            }public static void studentMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n=== Student Menüsü ===");
            System.out.println("1- View Profile");
            System.out.println("2- View Courses");
            System.out.println("3- View Grades");
            System.out.println("4- View GPA");
            System.out.println("5- Logout");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> viewProfile();
                case 2 -> listCourses();
                case 5 -> running = false;
            }
        }
    }public static void viewProfile() {
        System.out.println("Email giriniz: ");
        String email = scanner.next();
        List<Student> students = studentService.findAll();
        for (Student s : students) {
            if (s.getEmail().equals(email)) {
                System.out.println("ID: " + s.getId());
                System.out.println("Ad: " + s.getFirstName());
                System.out.println("Soyad: " + s.getLastName());
                System.out.println("Email: " + s.getEmail());
                System.out.println("Öğrenci No: " + s.getStudentNumber());
                return;
            }
        }
        System.out.println("Öğrenci bulunamadı!");
    }public static void viewAllGrades() {
        List<Student> students = studentService.findAll();
        if (students.isEmpty()) {
            System.out.println("Kayıtlı öğrenci yok!");
            return;
        }
        for (Student s : students) {
            System.out.println("\n" + s.getFirstName() + " " + s.getLastName() + " (" + s.getStudentNumber() + ")");
            if (s.getGrades().isEmpty()) {
                System.out.println("  Not yok!");
            } else {
                for (Map.Entry<Course, Integer> entry : s.getGrades().entrySet()) {
                    System.out.println("  " + entry.getKey().getCourseName() + " : " + entry.getValue());
                }
            }
        }
    }
        }






