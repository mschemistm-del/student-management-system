package day41_cop_part_2_inheritance.J02;

public class Triangle extends Shape {
    public Triangle() {
    }

    @Override
    public void area(){
        System.out.println("üçgenin alanı="+(edge*edge/2));
    }
    public void perimeter(){

        System.out.println("üçgenin çevresi="+(3*edge));

    }

}

