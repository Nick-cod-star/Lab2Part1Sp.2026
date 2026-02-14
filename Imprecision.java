/**
 * Impercision, Get To Know You, and Diamond
 * @author Cristian Paraschiv
 * @version v1.0
 * @since 02/10/2026
 */
public class Imprecision
{
    public static void main(String [] args) {   
        
//Imprecision

/**Illustrates floating point imprecision when using large numbers
 * or very small numbers
 */
        double x = 12345.6789e200;
        double y,z;
        y=1/x;
        z=x*y;     
        
        System.out.println("The value of x is: " + x);
        System.out.println("The value of y is: " + y);
        System.out.println("The value of z is: " + z);
        System.out.println("The value of 1-z is: " +
                            "this adds more to the print" + (1-z));

//GetToKnowYou

/**
 * Get To Know You - Using one single println statement, the application prints out a new ln
 * for each new information.
 */

        System.out.println("Cristian Paraschiv\nAlcol and Other Drugs Studies is my major\n" +
                            "Biking is my favorite hobby");
                            
// Diamond
/**
 * This java application pints out a diamond shape that is made with 
 * asterisks. There are 7 print statements, and on the line
 * four are 7 stars.
 */

        System.out.println("   *   ");
        System.out.println("  ***  ");
        System.out.println(" ***** ");
        System.out.println("*******");
        System.out.println(" ***** ");
        System.out.println("  ***  ");
        System.out.println("   *   ");
    }
}