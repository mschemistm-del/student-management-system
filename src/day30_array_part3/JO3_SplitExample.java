package day30_array_part3;

public class JO3_SplitExample {
    public static void main(String[] args) {
        
        String word="adam";
        String[] letters=word.split("");
        String result="";
        for (int i = 0; i < letters.length; i++) {
            if (i%2==0){
                System.out.println("letters[i]="+letters[i].toUpperCase());  
            }else {
                result += letters[i].toLowerCase();
            }
            System.out.print(result);
            
        }
        
        
        
        
    } 
    
    
}
