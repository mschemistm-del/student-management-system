package day49_exception_part_2;

public class StudentNotFoundException extends RuntimeException {

    public StudentNotFoundException() {
        super("message");
    }
}
