package day25_string_part_4;

public class J03_IsBlank_IsEmpty {
    public static void main(String[] args) {
       String result=" ";
        System.out.println("result.isBlank()= "+result.isBlank());//isBlank string boşluğuna bakar, değer olarak
        System.out.println("result.isEmpty()= "+result.isEmpty());//isEmpty ise uzunluğa bakar boşluğu karakter olark görür

        String result1=" ";
        result1=result1.trim();
        System.out.println("result.isBlank()= "+result.isBlank());//isBlank string boşluğuna bakar, değer olarak
        System.out.println("result.isEmpty()= "+result.isEmpty());//isEmpty ise boşluğu karakter olark görür
// bir pasword boşluk kabul etmez yani blank

        String password="           "; // GEÇERLİ DEĞİL, boş ise

        if (password.isBlank()){

            System.out.println("geçerli");

        }else
            System.out.println("geçersiz");

        if (password.isEmpty()){

            System.out.println("geçerli");

        }else
            System.out.println("geçersiz");



    }





}
