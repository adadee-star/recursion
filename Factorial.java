import java.util.Scanner;

public class Factorial {

    //main method
    public static void main(String[] args) {
        // create a Scanner object to read input
        Scanner scn = new Scanner(System.in);

        //prompt the user to enter a number
        System.out.print("Enter a number to calculate factorial: ");
        int n = scn.nextInt();

        // call the method to calculate factorial and print result
        System.out.println("Factorial of " + n + " is: " + factorial(n));
    }
    // method to calculate factorial of a number
    public static int factorial(int n) {
        //base case
        if (n == 0) return 1;

        //recursive call to calculate factorial
        return n * factorial(n - 1);
    }
}