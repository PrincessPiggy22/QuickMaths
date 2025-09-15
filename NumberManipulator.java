import java.util.Scanner;

public class NumberManipulator {
    public static Scanner scanner = new Scanner(System.in);

    public static Double getInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextDouble();
    }
    public static void main(String[] args) {
        //Scanner input = new  Scanner(System.in);

        // Prompt the user to enter a decimal number
        // Store the input in a variable
        double userNum = getInput("Enter a Decimal: ");
        System.out.println("");


        // Print the smallest integer greater than or equal to the number
        double smallInt = Math.ceil(userNum);
        System.out.println("Smallest Int >= " +userNum +" is " + (int)smallInt);

        // Print the largest integer less than or equal to the number
        double largeInt = Math.floor(userNum);
        System.out.println("Largest Int <= " +userNum+ " is " + (int)largeInt);

        // Print the integer that is closest to the number (ties go to even)
        double rintInt = Math.rint(userNum);
        System.out.println("Int Closest(rint) to " +userNum+ " is " + (int)rintInt);

        // Print the integer closest to the number (standard rounding)
        double roundInt = Math.round(userNum);
        System.out.println("Int Closest to " +userNum+ " is " + (int)roundInt);

        System.out.println("");

        // BONUS:
        System.out.println("BONUS");
        System.out.println("__________________");
        System.out.println("");

        // Cast the number to an int and print the character it represents
        char numChar = (char)(int)userNum;
        System.out.println("Your number represents the " + numChar + " character");

        // Add 1 to that number and print the next character
        char addOneNumChar = (char)((int)userNum+1);
        System.out.println("The character after " + numChar + " is " + addOneNumChar);

        // Format a summary table using formatted output
        // IDK how to do that
    }
}
