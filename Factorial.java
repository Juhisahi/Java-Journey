import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.print("Enter a integer number: ");
        int num = sc.nextInt();
        long fact = 1;

        if (num < 0) {
            System.out.println("Factorial is not defined for negative numbers");
        }
        else {
            for (int i = 2; i <= num; i++) {
                fact *= i;
                //example --> num = 5
                //process --> 1 * 2 = 2 * 3 = 6 * 4 = 24 * 5 = 120
            }
        }
        System.out.println("Factorial of "+ num + " is " + fact);
    }//Factorial is calculated by initializing fact = 1 and multiplying it by every number from 2 to the given number using a loop; for 0 and 1, the loop doesn't execute, so the result remains 1.
}

//Time Complexity: O(n)
//Space Complexity: O(1)