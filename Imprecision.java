import java.util.Scanner;

/**
 * Lab 2 has three challenges that are combined under one Public Class Manin:
 * Imprecision, Get To Know You, and Diamond.
 * The Imprecision class demonstrates floating-point math, escape sequences, and console shapes.
 * @author Cristian Paraschiv
 * @version v1.0
 * @since 02/10/2026
 */
public class Imprecision {
    public static void main(String[] args) {
        // vars including the constants
        double x, y, z;
        
        Scanner input = new Scanner(System.in);

        // Part 1 - Imprecision
        
        x = 12345.6789e200;
        y = 1 / x;
        z = x * y;

        // output
        System.out.println("The value of x is: " + x);
        System.out.println("The value of y is: " + y);
        System.out.println("The value of z is: " + z);
        System.out.println("The value of 1-z is: " + (1 - z) + "\n");

        // Part 2 - Get To Know You
        
        System.out.println("Cristian Paraschiv\nAlcohol and Other Drugs Studies\nBiking is my favorite hobby\n");

        // Part 3 -  Diamond shape
        /**

         * This java application pints out a diamond shape that is made with 

         * asterisks. There are 7 print statements, and on the line

         * four are 7 stars.

         */
        System.out.println("   *");
        System.out.println("  ***");
        System.out.println(" *****");
        System.out.println("*******");
        System.out.println(" *****");
        System.out.println("  ***");
        System.out.println("   *");
    }
}
