package day41_cop_part_2_inheritance.J02;

public class Square extends Shape {
    public Square() {
    }

    public void area(){
        System.out.println("karenin alanı="+(edge*edge));

    }
    public void perimeter(){

        System.out.println("karenin çevresi="+(edge*4));
    }
}
