//Richard Rosenthal
//50402854
//import Scanner
import java.util.Scanner;
//create class and main method
public class HogwartsSpellAnalyzerBonus {
    public static void main(String [] args){
        String [] spells = {"Expelliarmus", "Lumos", "Wingardium Leviosa", "Expecto Patronum", "Accio" };
        int [] scores = new int[5];
        Scanner myScanner = new Scanner(System.in);

        System.out.println("Welcome to Hogwarts Spell Analyzer!");
        System.out.println();

        for(int i = 0; i < spells.length; i++){
            System.out.print("Enter effectiveness score for the " + spells[i] + ": ");
            scores[i] = myScanner.nextInt();
        }
        System.out.println();

        double[] powers = calculatePowers(scores);
        printTable(spells, scores, powers);



    }//end main
    public static double [] calculatePowers(int[] scores){
        final double POWER_FACTOR = 1.5;
        double[] powers = new double[5];
        for(int i = 0; i < scores.length; i++) {
            powers[i] = scores[i] * POWER_FACTOR;
        }
        return powers;
    }//end method calculatePowers

        public static void printTable(String[] spells, int[] scores, double[] powers){

            // header
            System.out.printf("%-25s%-10s%-10s%n", "Spell", "Score", "Power");
            System.out.println("----------------------------------------");

            // table rows
            for(int i = 0; i < spells.length; i++){
                System.out.printf("%-25s%-10d%-10.1f%n",
                        spells[i], scores[i], powers[i]);
            }
        }//end method printTable

}//end class
