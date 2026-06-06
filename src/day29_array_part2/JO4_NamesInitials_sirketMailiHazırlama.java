package day29_array_part2;

import java.util.Arrays;

public class JO4_NamesInitials_sirketMailiHazırlama {

    public static void main(String[] args) {

        String [] names={"Nesibe Dadas","Zehra Takci","Faruk Toprak"};

        //NB,ZT,FT
        /*

        zt@company.com gibi otomatik mail hazırlansın
        aynı harfler gelirse numara versin mesela zt1@com gibi
         */
      String[]result= initialsOfNames(names);

        System.out.println(Arrays.toString(result));


    }

    private static String[] initialsOfNames(String[] names) {
       String [] initialsOfNames=new String[names.length];
        for (int i = 0; i < names.length; i++) {
            String currentName=names[i];
            int boşluk=currentName.indexOf(" ");
            String initials="" +currentName.charAt(0) + currentName.charAt(boşluk+1);

            initialsOfNames[i]=initials.toLowerCase()+"@gmail.com";
        }
        return initialsOfNames;

    }
}
