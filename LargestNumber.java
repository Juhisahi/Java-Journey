import java.util.Scanner;
public class LargestNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers:");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();

        //Approach 1:
        //if-elseif approach -- Repeats comparison conditions ; Doesn't handle equal numbers clearly ; More repetitive
//        if (num1 > num2 && num1 > num3) {
//            System.out.println(num1+ " is the gratest");
//        } else if (num2 > num1 && num2 > num3) {
//            System.out.println(num2+ " is the gratest");
//        } else {
//            System.out.println(num3+ " is the gratest");
//        }

        //Approach 2:
        // Uses two independent if statements -- Handles equal numbers correctly ; Cleaner and easier to maintain
//        int largest = num1; //Compares each number with largest
//         if (num2 > largest) {
//             largest = num2;
//         }
//         if (num3 > largest) {
//             largest = num3;
//         }
//         System.out.println(largest + " is the greatest number");

        //Approach 3:
        // Math.max -- is a built-in method in Java that returns the greater of two numbers ;
        int largest = Math.max(num1, Math.max(num2, num3));
        System.out.println(largest + " is the greatest number");
    }
}
//Time Complexity: O(1) – Only two comparisons.
//Space Complexity: O(1) – Uses a fixed number of variables.
