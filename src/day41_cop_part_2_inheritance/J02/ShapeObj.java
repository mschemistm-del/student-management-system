package day41_cop_part_2_inheritance.J02;

public class ShapeObj {
    public static void main(String[] args) {
        Triangle triangle=new Triangle();
        triangle.edge=3;
        triangle.area();
        Square square=new Square();
        square.edge=3;
        square.area();
/*
Benim bu sınıfım ne özelliklere sahip olsun?" diye soruyorsan, o sınıfın (Triangle veya Square) içine Constructor yazarsın.

"Benim bu sınıfım, ana sınıfın (Shape) davranışını nasıl kendine göre değiştirsin?" diye soruyorsan, yine o sınıfın (Triangle veya Square) içine Override yazarsın.

"Bu veriyi dışarıya nasıl güvenle açayım?" diye soruyorsan, o değişkenin bulunduğu sınıfın (Shape) içine Getter/Setter yazarsın.
 */

    }
}
