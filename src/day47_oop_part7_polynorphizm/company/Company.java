package day47_oop_part7_polynorphizm.company;

import java.util.ArrayList;
import java.util.Arrays;

public class Company {
    public static void main(String[] args) {
        Manager manager=new Manager("ismail","male",25);
        Asistant asistant=new Asistant("mnvvr","female",25);
        Developer developer1=new Developer("SlM","male",29);
        Developer developer2=new Developer("MHMT","male",29);
        Developer developer3=new Developer("ALİ","male",32);
        Tester tester1=new Tester("jale","female",25);
        Tester tester2=new Tester("naci","male",35);
        Tester tester3=new Tester("tuba","female",25);

        ArrayList<Person> employeeList=new ArrayList<>();
        employeeList.add(tester1);
        employeeList.add(tester2);
        employeeList.add(tester3);
        employeeList.add(developer1);
        employeeList.add(developer2);
        employeeList.add(developer3);
        employeeList.add(manager);
        employeeList.add(asistant);
        employeeList.addAll(Arrays.asList(manager,asistant,developer3,developer1,developer2,tester3,tester1,tester2));
     /*for (Person person:employeeList){
     if (person.branch.equals("Developer")){
             System.out.println(person);

         }

         }
 eğer branch a bakmadan kelime yi sçersen instanceof deyip istediğin kelimleri sçersin
      */
        for (Person person:employeeList){
            if (person instanceof Manager){
                System.out.println(person);
            }
        }
    }

    }

