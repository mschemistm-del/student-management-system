package task_of_graduation.util;

import task_of_graduation.entity.Course;

import java.util.Map;

public class GPAUtil {
    public  static  double calculateGPA(Map<Course, Integer>grades){
       if(grades.isEmpty())return 0.0;
       double total=0;
       for (Integer grade:grades.values()){
           if (grade>=90)
               total+=4.0;
           else if (grade>=80)
           total+=3.0;
           else if (grade>=70)
           total+=2.0;
           else if (grade>=60)
           total+=1.0;

           }
               return  total/grades.size();



    }

}
