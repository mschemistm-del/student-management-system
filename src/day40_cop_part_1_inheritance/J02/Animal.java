package day40_cop_part_1_inheritance.J02;

public class Animal {
    private String name;
    private String breed;
    private String gender;
    private int age;
    private String color;
    //gizli,default cons var
    /*
    public Animal(){

    super();
    }
    */
    public Animal(String name, String breed, String gender, int age, String color) {
        //this.name = name;
        setName(name);
        //this.breed = breed;
        setBreed(breed);
        //this.gender = gender;
        setAge(age);

       // this.age = age;
        setColor(color);
        //this.color = color;
    }
    //private atamamyı kontrol altına almak için yapılır




    public String getName() { // "Sınıfın içindeki veriyi bana getir."
        return name; //ismi döndür
    }

    public void setName(String name) { //"Bu veriyi al ve sınıfın içine kaydet."
        this.name = name;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age<0){
            System.out.println("hatalı");
            System.exit(1);
        }
        this.age = age;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;


    }
}
