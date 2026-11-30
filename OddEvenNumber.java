import java.util.Scanner;
public class OddEvenNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Please Enter a Integer number: ");
        int num = sc.nextInt();

        // using if-else -- simple and easy to understand
        if(num % 2 == 0) {
            System.out.println(num + " is an even number");
        }
        else {
            System.out.println(num + " is an odd number");
        }

        // using ternary operator -- Shorter conditional expressions
        String result = (num % 2 == 0) ? "Even" : "Odd"; // condition ? value if true : value if false;
        System.out.println(num + " is an " + result + " number");
    }
}

// Time Complexity -- O(1)
//Space Complexity -- O(1)
