package creditrivercreditcards;

import java.util.Scanner;
import java.io.*;

/*
Carter Wells 756118
Date: 5 June 2024
Course: Grade 10 Digital Technology and Innovations
Title: Credit River Credit Cards
Description: A program where you play rock paper scissors with a computer
VARIABLE DICTIONARY: 
    (String) fileName           The file name for ledger.dat
    (int) customers             Keeps count of the number of customers to later find the average
    (double) averageBal         Keeps track of all the final balances added together, later to be divided by customers and become the average
    (double) highestBal         Keeps track of the highest final balance
    (double) lowestBal          Keeps track of the lowest final balance
    (String) highestAccNum      Keeps track of the account number with the highest balance
    (String) lowestAccNum       Keeps track of the account number with the lowest balance
    (String) accNum             Account number of each line/customer
    (double) intBal             Inital balance of each line/customer
    (double) purc               Purchace made of each line/customer
    (double) payment            Payment made of each line/customer
    (Scanner) sc                Scanner object for reading file
 */
public class CreditRiverCreditCards {

    public static void main(String[] args) {
        //Variables
        String fileName = "ledger.dat";
        Scanner sc = null;
        int customers = 0;
        double averageBal = 0;
        double highestBal = 0;
        double lowestBal = 0;
        String highestAccNum = null;
        String lowestAccNum = null;
        try {
            //Opens the file
            sc = new Scanner(new File(fileName));
            //Runs while there is a next line in the file
            while (sc.hasNextLine()) {
                //Stores the account number in type string
                String accNum = sc.next();
                //Stores inital balance, purchace, and payments in type double
                double iniBal = sc.nextDouble();
                double purc = sc.nextDouble();
                double payment = sc.nextDouble();
                //Moves scanner to the next line
                sc.nextLine();
                //Calculate the final balance
                double finalBal = calcBalance(iniBal, purc, payment);
                //Adds the final balance to the average balance that will later be calculated
                averageBal += finalBal;
                //If it is the first line when customers is 0, it will set lowest and highest to those numbers
                if (customers == 0) {
                    lowestBal = finalBal;
                    lowestAccNum = accNum;
                    highestBal = finalBal;
                    highestAccNum = accNum;
                } else {
                    //Checks if the final balance is lower or higher than the lowest balance or highest balance
                    if (finalBal < lowestBal) {
                        lowestBal = finalBal;
                        lowestAccNum = accNum;
                    }
                    if (finalBal > highestBal) {
                        highestBal = finalBal;
                        highestAccNum = accNum;
                    }
                }
                //Increases the customers count
                customers++;

                //Prints out a table of the values, uncomment to see
                //System.out.printf("%6s %12.2f %12.2f %12.2f %12.2f\n",accNum, iniBal, purc, payment, finalBal);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        //Closes the file
        sc.close();
        //Calculates the average balance by dividing by the number of customers
        averageBal = averageBal / customers;
        //Prints out the highest final balance along with the account number
        System.out.printf("%s has the highest final balance of $%.2f\n", highestAccNum, highestBal);
        //Prints out the lowest final balance along with the account number
        System.out.printf("%s has the lowest final balance of $%.2f\n", lowestAccNum, lowestBal);
        //Prints out the average final balance
        System.out.printf("The average final balance is $%.2f\n", averageBal);
    }

    public static double calcBalance(double b, double p, double d) {
        //Calculates final balance
        final double r = 0.28;
        double f = (1 + (r / 12.0)) * b - d + p;
        return f;
    }
}
