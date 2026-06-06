package day18_class_objects.pac_02;

public class Dog {
   public String name;
   public String color;
   public String breed;
    public int age;

    public void bark(){

       System.out.println(name+"is barking");
       
   }
     public void sleep(){

         System.out.println(name+"is sleeping");
         
     }



    @Override
    public String toString() {
        return "Dog{" +
                "name='" + name + '\'' +
                ", color='" + color + '\'' +
                ", breed='" + breed + '\'' +


                '}';
    }
}
