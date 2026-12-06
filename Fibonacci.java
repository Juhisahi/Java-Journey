import java.util.Scanner;
public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of terms: ");
        int limit = sc.nextInt();

        // First Approach
//        int firstNum = 0;
//        int secondNum = 1;
//        int nextNum;
//
//        for (int i = 1; i <= limit; i++) {
//            System.out.print(firstNum + " , ");
//            nextNum = firstNum + secondNum;
//            firstNum = secondNum;
//            secondNum = nextNum;
//        }

        // More optimized and readable Approach
        int first = 0, second = 1;

        for (int i = 0; i < limit; i++) {
            System.out.print(first);

            if (i < limit - 1) { //This condition checks whether the current iteration is the last iteration.
                System.out.print(", ");// to avoid the extra comma in the end
            }
            int next = first + second;
            first = second;
            second = next;
        }
    }
}
//Time Complexity	O(n)
//Space Complexity	O(1)
