import java.util.Scanner;

public class PrintDecreasing {
    
public static void main(String[] args) throws Exception {
    // create a Scanner object to read input
      Scanner scn = new Scanner(System.in);

      //prompt the user to enter a number
        System.out.print("Enter a number: ");
        int n = scn.nextInt();

        // call the method to print decreasing from n to 1
        printDecreasing(n);
    }

    // method to print numbers decreasing from n to 1
    public static void printDecreasing(int n) {
        //base case
        if (n == 0)  return;

        //print the current value of n
        System.out.println(n);

        //recursive call to print the next smaller number
        printDecreasing(n - 1);
    }
}