package task_of_graduation.util;

import task_of_graduation.entity.Student;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileUtil {
    //önce yazalım
    public static  void saveStudents(List<Student>students){
      try {
          PrintWriter writer = new PrintWriter(new FileWriter("students.txt"));
          for (Student s : students) {
              writer.println(s.getId() + "," + s.getFirstName() + ", " + s.getLastName() + "," + s.getEmail() + "," + s.getStudentNumber());
          }
          writer.close();


      } catch (IOException e) {
          System.out.println("Dosya yazma hatası = " + e.getMessage());
          throw new RuntimeException(e);
      }

    }
    //şimdi okuyalım
    public static List<String>loadStudents() throws FileNotFoundException {
        List<String> lines = new ArrayList<>();
        try {
            Scanner scanner = new Scanner(new File("students.txt"));
            while (scanner.hasNextLine()) {
                lines.add(scanner.nextLine());

            }
            scanner.close();
        } catch (IOException e) {
            System.out.println("Dosya yazma hatası = " + e.getMessage());
        }
        return lines;
    }

}
