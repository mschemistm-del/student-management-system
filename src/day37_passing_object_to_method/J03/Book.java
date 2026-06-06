package day37_passing_object_to_method.J03;

public class Book {
   String author;
   String name;
   int year;

    @Override
    public String toString() {
        return "Book{" +
                "author='" + author + '\'' +
                ", name='" + name + '\'' +
                ", year=" + year +
                '}';
    }

    public Book(String author, String name, int year){
    this.author=author;
    this.name=name;
    this.year=year;


}


}
