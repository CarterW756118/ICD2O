package mathformulas;
import java.util.Scanner;
import java.lang.Math;

/*
Carter Wells 756118
Date: 28 March, 2024
Course: Grade 10 Digital Technology and Innovations
Title: Java and Math Formulas 
Description: A program that will give people a choice of four calculations. The area of a rectangle, area of a circle, volume and surface area of a cylinder, and period of a pendulum.
*/

public class MathFormulas { 
    public static void main(String[] args) 
    {
        Scanner kb = new Scanner(System.in);
        //Prints out options for the user
        System.out.println("Choose an option for which formula to use by entering in the letter: ");
        System.out.println("A) Rectangle area");
        System.out.println("B) Circle area");
        System.out.println("C) Cylinder volume and surface area");
        System.out.println("D) Period of a Pendulum");
        //The character the user entered is stored in the char called input, converted to lowercase, and gets the first character from the charAt function
        char input = kb.nextLine().toLowerCase().charAt(0);
        //The following if statements check if str is equal to either a,b,c,d and runs the code of one is equal, otherwise if none are equal, the program exits
        if(input == 'a')
        {
            //Defines the variables length and width as doubles
            double length = 0;
            double width = 0;
            //Asks the user for the length and stores the inputed double in length
            System.out.println("Enter the length of the rectangle: ");
            length = kb.nextDouble();
            //Asks the user for the width and stores the inputed double in width
            System.out.println("Enter the width of the rectangle: ");
            width = kb.nextDouble();
            //Multiply length by width and stores the result in the double called area
            double area = length * width;
            //Outputs the area and shows 2 decimal points
            System.out.printf("The area of the rectangle is: %.2f units squared \n", area);
        }
        else if(input == 'b')
        {
            //Defines the variable radius as double
            double radius = 0;
            //Asks the user for radius and stores the inputed double in radius
            System.out.println("Enter the radius of the circle: ");
            radius = kb.nextDouble();
            //Calculates area and stores it in the double called area
            double area = Math.PI*Math.pow(radius,2);
            //Outputs the area and shows 2 decimal points
            System.out.printf("The area of the circle is: %.2f units squared \n", area);
        }
        else if(input == 'c')
        {
            //Defines the variables height and radius as doubles
            double height = 0;
            double radius = 0;
            //Asks the user for height and stores the inputed double in height
            System.out.println("Enter the height of the cylinder: ");
            height = kb.nextDouble();
            //Asks the user for radius and stores the inputed double in radius
            System.out.println("Enter the radius of the cylinder: ");
            radius = kb.nextDouble();
            //Calculates volume and area and stores them in their respective doubles
            double volume = Math.PI * Math.pow(radius,2) * height;
            double surfaceArea = 2*Math.PI*radius*height + 2*Math.PI*Math.pow(radius,2);
            //Outputs both the the volume and surface area and shows 2 decimal places
            System.out.printf("The volume of the cylinder is: %.2f units cubed and the surface area is: %.2f units squared \n", volume, surfaceArea);
        }
        else if(input == 'd')
        {
            //Defines the double (constant) called gravity and the user does not change this and it is only used for the calculation
            final double gravity = 9.8;
            //Defines the variables length as a double
            double length = 0;
            //Asks the user for the length and stores the inputed double in length
            System.out.println("Enter the length of the pendulum in meters: ");
            length = kb.nextDouble();
            //Calculates the period and stores it in the double called period
            double period = 2*Math.PI*(Math.sqrt(length/gravity));
            //Outputs the result and shows 2 decimal places
            System.out.printf("The period of time takes for the pendulum to make a back and forth swing is: %.2f seconds \n", period);
        }
        else
        {
            //If the inputed option is not a,b,c, or d, it will output the statement below and stop the program
            System.out.println("Please only input one of the four options");
        }
    }
}
