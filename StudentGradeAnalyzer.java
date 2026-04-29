//Richard Rosenthal
//50402854
//import Scanner
import java.util.Scanner;

public class StudentGradeAnalyzer {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        String[] names = new String[3];
        double[] scores = new double[3];

        System.out.println("Welcome to the Student Grade Analyzer!");
        System.out.println();

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter student name: ");
            names[i] = myScanner.nextLine();
            System.out.print("Enter " + names[i] + "'s quiz score: ");
            scores[i] = myScanner.nextDouble();
            myScanner.nextLine();
            System.out.println();
            }

            String[] results = getResults(scores);
            int passingCount = countPassing(scores);

            for (int i = 0; i < names.length; i++) {
                System.out.println( names[i] + " - " + scores[i] + " " + results[i]);
            }
            System.out.println();

            System.out.println("Number of students who passed: " + passingCount);


        }//end main

        public static String[] getResults(double[] scores) {
            String[] results = new String[3];

            for(int i = 0; i < scores.length; i++) {
                if (scores[i] >= 70) {
                    results[i] = "Pass";
                }else{
                    results[i] = "Fail";
                }
            }
            return results;
        }//end method getResults

        public static int countPassing(double[] scores) {
            int count = 0;

            for(int i = 0; i < scores.length; i++) {
                if (scores[i] >= 70) {
                    count++;
                }
            }
            return count;
        }//end method countPassing

}//end class
