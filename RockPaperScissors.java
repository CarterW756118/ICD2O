package rockpaperscissors;
import java.util.Scanner;

/*
Carter Wells 756118
Date: 23 May 2024
Course: Grade 10 Digital Technology and Innovations
Title: Rock Paper Scissors 
Description: A program where you play rock paper scissors with a computer
VARIABLE DICTIONARY: 
    player  (char)   The option (r,p,s) the player chose
    opponent_random    (int)   The variable that will be a random number 0-2
    opponent    (char)  The converted generated number from opponent_random into char (r,p,s)
    valid   (boolean)   Checks if user input is valid
    kb  (Scanner)   The scanner object for input
    max_rounds  (int)   The number of rounds the player chooses to play
    round  (int)   The current round playing starting from 0 until it reaches max_rounds
    score_player    (int)   The score of the player and how many times won
    score_opponent  (int)   The score of the computer and how many times won
*/

public class RockPaperScissors
{
    public static void main(String[] args) 
    {
        //Defines scanner
        Scanner kb = new Scanner(System.in);
        //Defines variables
        boolean valid = false;
        int max_rounds = 0;
        int round = 1;
        int score_player = 0;
        int score_opponent = 0;
        //Prints out welcome message
        System.out.printf("Welcome to rock paper scissors!\n");
        //Menu for how many rounds to play (runs until user gives valid int above or equal to 1)
        do 
        {
            System.out.printf("How many rounds would you like to play?: \n");
            //Sets max_rounds to the int user input
            max_rounds = kb.nextInt();
            //Sets valid boolean to check if input is valid or not
            valid = max_rounds >= 1;
        } while (!valid);
        //Runs while the round is less than max_rounds so it plays the amount of rounds the user input
        while (round <= max_rounds) 
        {
            //Prints out what round it is
            System.out.printf("----------------------\nRound %d / %d\n----------------------\n", round, max_rounds);
            //Defines the player variable as char
            char player = 0;
            //Menu for chosing rock, paper, or scissors and runs until valid input
            do 
            {
                //Outputs the options
                System.out.printf("Please choose an option: \nr: Rock \np: Paper \ns: Scissors \n");
                //Sets player variable to the char the user input
                player = kb.next().toLowerCase().charAt(0);
                //Sets valid boolean to check if input is valid or not
                valid = (player == 'r') || (player == 'p') || (player == 's');
            } while (!valid);
            //Generates random number 0-2 in the opponent_random int variable
            int opponent_random = (int) (Math.random() * 3);
            //Defines opponent as char
            char opponent = 0;
            //Switch case to set opponent to the correct char based on what the random int was =
            switch (opponent_random) 
            {
                case 0:
                    opponent = 'r';
                    System.out.println("The computer chose rock");
                    break;
                case 1:
                    opponent = 'p';
                    System.out.println("The computer chose paper");
                    break;
                case 2:
                    opponent = 's';
                    System.out.println("The computer chose scissors");
                    break;
            }
            //Checks if there is a tie
            if (player == opponent) 
            {
                System.out.println("Tie!");
            }
            //Checks what the player chose and if the player won or lost compared to the computer and adds score accordingly
            else if (player == 'r') 
            {
                if (opponent == 'p') 
                {
                    System.out.println("You Lost! Paper beats rock!");
                    score_opponent++;
                } 
                else if (opponent == 's') 
                {
                    System.out.println("You Won! Rock beats scissors!");
                    score_player++;
                }
            } 
            else if (player == 'p') 
            {
                if (opponent == 'r') 
                {
                    System.out.println("You Won! Paper beats rock!");
                    score_player++;
                } 
                else if (opponent == 's') 
                {
                    System.out.println("You Lost! Scissors beats paper!");
                    score_opponent++;
                }
            } 
            else if (player == 's') 
            {
                if (opponent == 'r') 
                {
                    System.out.println("You Lost! Rock beats scissors!");
                    score_opponent++;
                } 
                else if (opponent == 'p') 
                {
                    System.out.println("You Won! Scissors beats paper!");
                    score_player++;
                }
            }
            //Prints out the current score
            System.out.printf("----------------------\nScore: %d - %d\n----------------------\n", score_player, score_opponent);
            //Adds one to the current round
            round++;
        }
        //Prints game over once all the rounds have been finished and the while loop is done
        System.out.printf("Game Over!\n");
        //Checks if player won or lost overall
        if (score_player > score_opponent) 
        {
            System.out.printf("You won the most rounds!\n");
        } 
        else if (score_player < score_opponent) 
        {
            System.out.printf("The computer won the most rounds!\n");
        } 
        else 
        {
            System.out.printf("You tied the score!\n");
        }
        //Closes the scanner
        kb.close();
     }
}
