//Richard Rosenthal
//50402854
//import Scanner
import java.util.Scanner;
//create class and main method
public class CashBackCalculatorV2 {
    public static void main (String [] args){
        final double CASH_BACK_RATE = 0.02;
        Scanner myScanner = new Scanner(System.in);
        double [] purchases = new double[3];

        System.out.println("Welcome to the Cashback Calculator!");
        System.out.println();

        for(int i = 0; i < 3; i++){
            System.out.print("Enter a purchase amount: $");
            purchases[i] = myScanner.nextDouble();
        }
        System.out.println();

        double total = getTotal(purchases);
        double cashback = cashbackCalculator(total, CASH_BACK_RATE);

        System.out.printf("Total spending = $%.2f%n", total);
        System.out.printf("Total cashback earned = $%.2f%n", cashback);


    } // end main

    public static double getTotal(double [] purchases){
        double total = 0;
        for(int i = 0; i < purchases.length; i++){
            total += purchases[i];
        }
        return total;
    }//end method getTotal

    public static double cashbackCalculator (double total, double CASH_BACK_RATE){
        double cashback = total * CASH_BACK_RATE;

        return cashback;
    }//end method cashbackCalculator

} // end class
