package onmyown_tasks;

public class J11_StudentScores {
    /*Create a 2D array with scores of students for Math, Chemistry, History, and
    Sport. Each row in the scores array represents a student, and each column
    represents their scores in different subjects.
            1. Calculate the average score of student-1
            2. Calculate the total math scores

     */
    public static void main(String[] args) {
        int[] [] scores={ {90,85,100}, {70,95,90} };
        String[] lessons={"math","chem","bio"} ;
        int sumRow=0;
        for (int i = 0; i < scores[0].length; i++) {
            sumRow +=scores[0][i];
        }
        double average=sumRow/(double)scores[0].length;
        System.out.println("student1 average:"+average);
        int sumRow1=0;
        for (int i = 0; i < scores[1].length; i++) {
            sumRow1 +=scores[0][i];
        }
        double average1=sumRow1/(double)scores[1].length;
        System.out.println("student2 average:"+average1);

        int totalMath=0;
        for (int i = 0; i < scores.length; i++) {
            totalMath+=scores[i][0];


        }
        System.out.println("math.scores total:"+totalMath);
        int totalBio=0;
        for (int i = 0; i < scores.length; i++) {
            totalBio+=scores[i][2];
            System.out.println(totalBio);

        double averageBio=0;

            double averageBio1=totalBio/ scores.length;
            System.out.println(averageBio1);


        }


    }
}
